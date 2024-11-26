package com.ssafy.prip.user.application;

import com.ssafy.prip.auth.application.AuthService;
import com.ssafy.prip.auth.application.UserDetailsServiceImpl;
import com.ssafy.prip.mail.dto.CheckCodeDTO;
import com.ssafy.prip.user.domain.User;
import com.ssafy.prip.user.dto.UpdatePasswordRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserDetailsServiceImpl userDetailsService;
    private final AuthService authService;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void deleteUser() {
        User user = userDetailsService.getUserByContextHolder();
        user.delete();
    }

    @Transactional
    public void updateProfileImage(String url) {
        User user = userDetailsService.getUserByContextHolder();
        user.updateProfileImage(url);
    }

    @Transactional
    public void updatePassword(UpdatePasswordRequest updatePasswordRequest) {
        authService.checkCode(CheckCodeDTO.builder()
                .email(updatePasswordRequest.getEmail())
                .code(updatePasswordRequest.getCode())
                .build());
        User user = userDetailsService.getUserByContextHolder();
        String encodedPassword = passwordEncoder.encode(updatePasswordRequest.getNewPassword());
        user.updatePassword(encodedPassword);
    }

    @Transactional
    public void updateNickname(String nickname) {
        User user = userDetailsService.getUserByContextHolder();
//        System.out.println(userDetailsService.getAuthentication());
        user.updateNickname(nickname);
    }
}
