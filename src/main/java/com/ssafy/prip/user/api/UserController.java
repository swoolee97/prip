package com.ssafy.prip.user.api;

import com.ssafy.prip.auth.application.UserDetailsServiceImpl;
import com.ssafy.prip.user.application.UserService;
import com.ssafy.prip.user.domain.User;
import com.ssafy.prip.user.dto.UserMyPageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final UserDetailsServiceImpl userDetailsService;

    @GetMapping("/my-page")
    public ResponseEntity<?> getMyPage() {
        User user = userDetailsService.getUserByContextHolder();
        UserMyPageResponse response = UserMyPageResponse.builder()
                .userId(user.getId())
                .email(user.getEmail())
                .nickname(user.getNickname())
                .profileImage(user.getProfileImage())
                .build();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteUser() {
        userService.deleteUser();
        return ResponseEntity.ok("Account deleted successfully");
    }

}
