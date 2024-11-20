package com.ssafy.prip.user.application;

import com.ssafy.prip.global.config.JwtUtil;
import com.ssafy.prip.user.domain.User;
import com.ssafy.prip.user.infrastructure.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RedisTemplate<String, Object> redisTemplate;
    private final JwtUtil jwtUtil;
    public void deleteUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        // 사용자의 JWT 토큰이 Redis에 있다면 삭제
        redisTemplate.delete(jwtUtil.generateToken(email));
        userRepository.delete(user);
    }


}
