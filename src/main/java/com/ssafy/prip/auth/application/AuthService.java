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
import com.ssafy.prip.user.domain.User;
import com.ssafy.prip.user.enums.Role;
import com.ssafy.prip.user.infrastructure.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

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
        String accessToken = jwtProvider.generateAccessToken(authentication);
        String refreshToken = jwtProvider.generateRefreshToken(authentication);
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("없다리또"));
        if (user.isDeleted()) {
            throw new DeletedUserException(ExceptionMessage.DELETED_USER_FAILED);
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidSignInException(ExceptionMessage.INVALID_SIGN_IN_CREDENTIALS);
        }
        System.out.println(user.getId());
        // Redis에 리프레시 토큰 저장
        jwtRepository.save(user.getId(), refreshToken);

        return SignInResponse.builder()
                .message("로그인 성공")
                .accessToken(accessToken)
                .refreshToken(refreshToken)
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

    private Authentication authentication(SignInRequest request) {
        Authentication authenticationToken = new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
        );
        return authenticationManagerBuilder.getObject().authenticate(authenticationToken);
    }
}
