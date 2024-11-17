package com.ssafy.prip.user.api;

import com.ssafy.prip.user.application.UserService;
import com.ssafy.prip.user.dto.SignInRequestDto;
import com.ssafy.prip.user.dto.SignInResponseDto;
import com.ssafy.prip.user.dto.SignUpRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/signIn")
    public ResponseEntity<?> signIn(@RequestBody SignInRequestDto request) {
        String token = userService.signIn(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(new SignInResponseDto(token));
    }

    @PostMapping("/signUp")
    public ResponseEntity<?> signUp(@RequestBody SignUpRequestDto request) {
        userService.signUp(request.getEmail(), request.getPassword(), request.getNickname());
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String token) {
        // 서버에서는 실제로 토큰을 무효화할 필요는 없지만, 필요시 로그아웃 처리 로직 추가 가능
        if (token == null || !token.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid token");
        }
        String jwtToken = token.substring(7); // "Bearer " 부분 제거
        userService.logout(jwtToken); // 블랙리스트 방식 처리 시 필요
        return ResponseEntity.ok("Logged out successfully");
    }

}
