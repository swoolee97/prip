package com.ssafy.prip.user.application;

import com.ssafy.prip.global.config.JwtUtil;
import com.ssafy.prip.user.domain.User;
import com.ssafy.prip.user.infrastructure.UserRepository;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String signIn(String email, String password) {
        Optional<User> user = userRepository.findByEmail(email);
        if (user.isEmpty() || !passwordEncoder.matches(password, user.get().getPassword())) { // 비밀번호 비교 수정
            throw new RuntimeException("Invalid email or password");
        }
        return jwtUtil.generateToken(email);
    }

    public void signUp(String email, String password, String nickname) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User newUser = User.builder()
                .email(email)
                .password(passwordEncoder.encode(password)) // 비밀번호 암호화
                .nickname(nickname)
                .build();

        userRepository.save(newUser);
    }

    public void logout(String token) {
        // 블랙리스트 방식? 후에 적용
    }

}
