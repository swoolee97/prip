package com.ssafy.prip.user.application;

import com.ssafy.prip.auth.application.UserDetailsServiceImpl;
import com.ssafy.prip.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserDetailsServiceImpl userDetailsService;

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
}
