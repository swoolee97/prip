package com.ssafy.prip.auth.api;

import com.ssafy.prip.auth.application.AuthService;
import com.ssafy.prip.auth.dto.SignInRequest;
import com.ssafy.prip.auth.dto.SignInResponse;
import com.ssafy.prip.auth.dto.SignUpRequest;
import com.ssafy.prip.user.domain.User;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
    public ResponseEntity<?> signIn(@RequestBody SignInRequest request, HttpServletResponse response) {
        SignInResponse signInResponse = authService.signIn(request);
        log.info(" 로그인 시도 .......... getAccessToken : " + signInResponse.getAccessToken());

        // 리프레시 토큰을 HttpOnly 쿠키로 설정
        Cookie refreshTokenCookie = new Cookie("refreshToken", signInResponse.getRefreshToken());
        refreshTokenCookie.setHttpOnly(true);
//        refreshTokenCookie.setSecure(false); // HTTPS 환경만 사용 => test에서는 false 설정 or 주석 처리
        refreshTokenCookie.setPath("/");
        refreshTokenCookie.setMaxAge(60 * 60 * 24 * 7); // 7일 만료 시간
        response.addCookie(refreshTokenCookie);

        return ResponseEntity.ok(Map.of("accessToken", signInResponse.getAccessToken(),
                "message", signInResponse.getMessage()
        ));
    }

    // 회원가입
    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@RequestBody SignUpRequest request) {
        log.info("@@@@@@@@@@@@@");
        User user = authService.signUp(request);
        log.info(" 회원가입 시도 ........... getUser : " + user.toString());
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/sign-out")
    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response) {
        // 1. 쿠키에서 Refresh Token 추출
        Cookie[] cookies = request.getCookies();
        if (cookies == null) {
            throw new RuntimeException("Refresh Token이 없음: 로그아웃 처리 불가");
        }

        Cookie refreshTokenCookie = null;
        for (Cookie cookie : cookies) {
            if ("refreshToken".equals(cookie.getName())) { // "refreshToken"이라는 이름의 쿠키 찾기
                refreshTokenCookie = cookie;
                break;
            }
        }

        if (refreshTokenCookie == null || refreshTokenCookie.getValue() == null) {
            throw new RuntimeException("Refresh Token이 없음: 로그아웃 처리 불가");
        }

        // 2. Refresh Token에서 사용자 ID 추출
        String refreshToken = refreshTokenCookie.getValue(); // 쿠키에서 Refresh Token 가져오기
        authService.logout(refreshToken);

        // 3. Refresh Token 쿠키 만료 처리 (브라우저에서 삭제)
        Cookie expiredCookie = new Cookie("refreshToken", null); // 새로 생성하며 null로 설정
        expiredCookie.setHttpOnly(true); // HttpOnly 설정 유지
        expiredCookie.setSecure(false); // HTTPS 환경에서 true로 설정
        expiredCookie.setPath("/"); // 전체 경로에 대해 유효
        expiredCookie.setMaxAge(0); // 즉시 만료
        response.addCookie(expiredCookie); // 만료된 쿠키를 응답에 추가

        return ResponseEntity.ok("Logged out successfully");
    }

    // 리프레시 토큰으로 액세스 토큰 재발급
    @PostMapping("/refresh")
    public ResponseEntity<?> refreshAccessToken(HttpServletRequest request, HttpServletResponse response) {
        // HttpOnly 쿠키에서 Refresh Token 추출
        System.out.println("=================");
        String refreshToken = getCookieValue(request, "refreshToken");
        if (refreshToken == null || refreshToken.isEmpty()) {
            return ResponseEntity.status(400).body(Map.of("error", "Refresh Token is missing"));
        }

        try {
            Map<String, String> tokens = authService.refreshAccessToken(refreshToken);
            Cookie newRefreshTokenCookie = new Cookie("refreshToken", tokens.get("refreshToken"));
            newRefreshTokenCookie.setHttpOnly(true);
            newRefreshTokenCookie.setSecure(false); // HTTPS 환경에서만 사용 -> test 에서는 false
            newRefreshTokenCookie.setPath("/");
            newRefreshTokenCookie.setMaxAge(60 * 60 * 24 * 7); // 7일
            response.addCookie(newRefreshTokenCookie);

            // 새 Access Token 반환
            return ResponseEntity.ok(Map.of("accessToken", tokens.get("accessToken")));
        } catch (RuntimeException e) {
            // 예외 발생 시 적절한 응답 반환 (예: Refresh Token 만료)
            return ResponseEntity.status(401).body(Map.of("error", e.getMessage()));
        }
    }

    private String getCookieValue(HttpServletRequest request, String cookieName) {
        if (request.getCookies() == null) {
            return null;
        }
        for (Cookie cookie : request.getCookies()) {
            if (cookie.getName().equals(cookieName)) {
                return cookie.getValue();
            }
        }
        return null;
    }

}
