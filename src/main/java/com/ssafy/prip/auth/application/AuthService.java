package com.ssafy.prip.auth.application;

import com.ssafy.prip.auth.dto.SignInResponseDto;
import com.ssafy.prip.auth.exception.DuplicatedEmailException;
import com.ssafy.prip.auth.exception.InvalidSignInException;
import com.ssafy.prip.global.config.JwtUtil;
import com.ssafy.prip.global.message.ExceptionType;
import com.ssafy.prip.token.application.TokenService;
import com.ssafy.prip.user.domain.User;
import com.ssafy.prip.user.enums.Role;
import com.ssafy.prip.user.infrastructure.UserRepository;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final TokenService tokenService;
    private final RedisTemplate<String, Object> redisTemplate;

    /*
    로그인 구현
    - email, password 로 인증
    - 성공 시 email 기반 jwt 발급
     */
    public SignInResponseDto signIn(String email, String password) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("없다리또"));
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new InvalidSignInException(ExceptionType.INVALID_SIGN_IN_CREDENTIALS);
        }

        String accessToken = jwtUtil.generateToken(email);
        String refreshToken = jwtUtil.generateRefreshToken(email);

        // Redis에 리프레시 토큰 저장 (유효기간 설정)
        redisTemplate.opsForValue()
                .set("refreshtoken:" + user.getId().toString(), refreshToken, jwtUtil.getExpirationTime(refreshToken),
                        TimeUnit.MILLISECONDS);

        return SignInResponseDto.builder()
                .profileImage("")
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .message("hi")
                .build();
    }


    /*
    회원가입 구현
    - email, password, nickname, profile image, role
    - role 기본 타입 = USER
     */
    public User signUp(String email, String password, String nickname) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new DuplicatedEmailException(ExceptionType.EMAIL_ALREADY_REGISTERED);
        }

        User newUser = User.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .nickname(nickname)
                .role(Role.USER)
                .build();

        return userRepository.save(newUser);
    }


    public void logout(String token) {
        long expiration = jwtUtil.getExpirationTime(token); // 토큰 만료 시간 계산
        redisTemplate.opsForValue().set(token, "blacklisted", expiration, TimeUnit.MILLISECONDS); // Redis에 저장
    }

    public boolean isBlacklisted(String token) {
        return redisTemplate.hasKey(token); // Redis에 토큰 존재 여부 확인
    }


}
