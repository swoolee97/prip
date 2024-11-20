package com.ssafy.prip.auth.api;

import com.ssafy.prip.auth.application.AuthService;
import com.ssafy.prip.auth.dto.SignInRequestDto;
import com.ssafy.prip.auth.dto.SignInResponseDto;
import com.ssafy.prip.auth.dto.SignUpRequestDto;
import com.ssafy.prip.token.dto.RefreshTokenRequestDto;
import com.ssafy.prip.token.dto.TokenResponseDto;
import com.ssafy.prip.user.domain.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    // 로그인
    @PostMapping("/sign-in")
    public ResponseEntity<?> signIn(@RequestBody SignInRequestDto request) {
        SignInResponseDto signInResponseDto = authService.signIn(request.getEmail(), request.getPassword());
        log.info(" 로그인 시도 .......... getAccessToken : " + signInResponseDto.getAccessToken());
        return ResponseEntity.ok(signInResponseDto);
    }

    // 회원가입
    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@RequestBody SignUpRequestDto request) {
        log.info("@@@@@@@@@@@@@");
        User user = authService.signUp(request.getEmail(), request.getPassword(), request.getNickname());
        log.info(" 회원가입 시도 ........... getUser : " + user.toString());
        return ResponseEntity.ok("User registered successfully");
    }

    // 로그아웃
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String token) {
        if (token == null || !token.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid token");
        }
        String jwtToken = token.substring(7);
        authService.logout(jwtToken);
        return ResponseEntity.ok("Logged out successfully");
    }

    // 리프레시 토큰으로 액세스 토큰 재발급
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshTokenRequestDto request) {
        TokenResponseDto tokenResponse = authService.refreshAccessToken(request.getRefreshToken());
        return ResponseEntity.ok(tokenResponse);
    }
}
