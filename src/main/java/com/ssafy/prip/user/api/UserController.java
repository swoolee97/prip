package com.ssafy.prip.user.api;

import com.ssafy.prip.S3.S3Service;
import com.ssafy.prip.auth.application.UserDetailsServiceImpl;
import com.ssafy.prip.plan.dto.PlanInfoDto;
import com.ssafy.prip.user.application.UserService;
import com.ssafy.prip.user.domain.User;
import com.ssafy.prip.user.dto.UpdateNicknameRequest;
import com.ssafy.prip.user.dto.UpdatePasswordRequest;
import com.ssafy.prip.user.dto.UserMyPageResponse;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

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

    private final S3Service s3Service;

    @Value("${cloud.aws.s3.profileImageBucketName}")
    private String BUCKET_NAME;

    @PostMapping("/profile-image")
    public ResponseEntity<?> setProfileImage(@RequestPart("image") MultipartFile image) throws IOException {
        String url = s3Service.uploadImageFile(image, BUCKET_NAME);
        userService.updateProfileImage(url);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/password")
    public ResponseEntity<?> updatePassword(@Valid @RequestBody UpdatePasswordRequest request) {
        userService.updatePassword(request);
        return ResponseEntity.ok("비밀번호가 성공적으로 변경되었습니다.");
    }

    @PatchMapping("/nickname")
    public ResponseEntity<?> updateNickname(@RequestBody UpdateNicknameRequest request) {
        userService.updateNickname(request.getNickname());
        return ResponseEntity.ok("닉네임이 성공적으로 변경되었습니다.");
    }

    @GetMapping("/liked")
    public ResponseEntity<List<PlanInfoDto>> getMyLikedPlans() {
        return ResponseEntity.ok(userService.getMyLikedPlanInfos());
    }
}
