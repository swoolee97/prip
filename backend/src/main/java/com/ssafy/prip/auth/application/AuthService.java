package com.ssafy.prip.auth.application;

import com.ssafy.prip.auth.dto.SignInRequest;
import com.ssafy.prip.auth.dto.SignInResponse;
import com.ssafy.prip.auth.dto.SignUpRequest;
import com.ssafy.prip.auth.exception.DeletedUserException;
import com.ssafy.prip.auth.exception.DuplicatedEmailException;
import com.ssafy.prip.auth.exception.InvalidSignInException;
import com.ssafy.prip.global.message.ExceptionMessage;
import com.ssafy.prip.jwt.application.JwtProvider;
import com.ssafy.prip.jwt.application.JwtService;
import com.ssafy.prip.jwt.application.JwtValidator;
import com.ssafy.prip.jwt.infrastructure.JwtRepository;
import com.ssafy.prip.mail.dto.CheckCodeDTO;
import com.ssafy.prip.mail.exception.WrongAuthenticationCodeException;
import com.ssafy.prip.user.domain.User;
import com.ssafy.prip.user.enums.Role;
import com.ssafy.prip.user.infrastructure.UserRepository;
import java.util.Collections;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private static final String WRONG_CODE_EXCEPTION_MESSAGE = "인증번호가 다릅니다";
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final JwtService jwtService;
    private final JwtValidator jwtValidator;
    private final JwtRepository jwtRepository;
    private final AuthenticationManagerBuilder authenticationManagerBuilder;

    /*
    회원가입 구현
    - email, password, nickname, profile image, role
    - role 기본 타입 = USER
     */
    public User signUp(SignUpRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicatedEmailException(ExceptionMessage.EMAIL_ALREADY_REGISTERED);
        }

        User newUser = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .nickname(request.getNickname())
                .role(Role.USER)
                .build();

        return userRepository.save(newUser);
    }

    /*
    로그인 구현
    - 인자 : email, password 를 갖는 sign-in request
    - authentication 메서드를 활용해서 request의 인증 진행 (spring security)
      - spring security의 context에 저장함 (*서버측)
    - 성공 시 id 기반 jwt 발급 (*클라이언트측)
     */
    public SignInResponse signIn(SignInRequest request) {
        Authentication authentication = authentication(request);
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("그런 유저는 없어요. 아 있었는데? 아니요 그냥 없어요."));
        if (user.isDeleted()) {
            throw new DeletedUserException(ExceptionMessage.DELETED_USER_FAILED);
        }
        Authentication userIdAuthentication = new UsernamePasswordAuthenticationToken(
                user.getId().toString(),
                null,
                authentication.getAuthorities()
        );
        String accessToken = jwtProvider.generateAccessToken(userIdAuthentication);
        String refreshToken = jwtProvider.generateRefreshToken(user.getId());
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidSignInException(ExceptionMessage.INVALID_SIGN_IN_CREDENTIALS);
        }

        // Redis에 리프레시 토큰 저장
        jwtRepository.save(user.getId(), refreshToken);

        return SignInResponse.builder()
                .message("로그인 성공")
                .id(user.getId())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .profileImage(user.getProfileImage())
                .build();
    }

    /*
    로그아웃 구현
    - 로그아웃 시도 시 token을 인자로 받음
    - context holder에 저장된 getName() => userId를 반환하도록 설정
    - userId 기반 redis에서 삭제
     */
    public void logout(String token) {
        String userId = jwtService.extractId(token);
        // redis에서 삭제
        jwtRepository.deleteById(Long.valueOf(userId));
    }

    /*
    Refresh Token으로 Access Token 재발급하는 메서드
    - Refresh Token은 쿠키에 저장됨
    - Refresh Token의 userId를 기반으로 Access Token을 재발급
     */
    public Map<String, String> refreshAccessToken(String refreshToken) {

        if (!jwtValidator.validateToken(refreshToken)) {
            throw new RuntimeException("유효하지 않은 Refresh Token입니다.");
        }

        if (jwtValidator.isTokenExpired(refreshToken)) {
            throw new RuntimeException("Refresh Token이 만료되었습니다. 다시 로그인해주세요.");
        }

        String userId = jwtService.extractId(refreshToken);

        String storedToken = jwtRepository.findById(Long.valueOf(userId));
        if (!refreshToken.equals(storedToken)) {
            throw new RuntimeException("저장된 Refresh Token과 일치하지 않습니다.");
        }

        Authentication authentication = authentication(userId);
        String newAccessToken = jwtProvider.generateAccessToken(authentication);

        // 6. 새 Refresh Token 생성 및 저장
        String newRefreshToken = jwtProvider.generateRefreshToken(Long.valueOf(userId));
        jwtRepository.save(Long.valueOf(userId), newRefreshToken);

        // 7. Access Token과 Refresh Token 반환
        return Map.of(
                "accessToken", newAccessToken,
                "refreshToken", newRefreshToken
        );
    }


    private Authentication authentication(SignInRequest request) {
        Authentication authenticationToken = new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
        );
        return authenticationManagerBuilder.getObject().authenticate(authenticationToken);
    }

    private Authentication authentication(String userId) {
        User user = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() -> new UsernameNotFoundException("사용자 없음"));
        // 권한 설정 (예: ROLE_USER)
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(user.getRole().name());

        // Authentication 객체 수동 생성
        return new UsernamePasswordAuthenticationToken(user.getId(), null, Collections.singleton(authority));
    }

    public void checkCode(CheckCodeDTO checkCodeDTO) {
        String storedCode = jwtRepository.findCodeByEmailAndRandomCode(checkCodeDTO);
        jwtRepository.delete(checkCodeDTO.getEmail());
        if (storedCode == null || !checkCodeDTO.getCode().equals(storedCode.toString())) {
            throw new WrongAuthenticationCodeException(WRONG_CODE_EXCEPTION_MESSAGE);
        }
    }
}
