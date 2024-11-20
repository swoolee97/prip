package com.ssafy.prip.token.application;

import com.ssafy.prip.global.config.JwtUtil;
import com.ssafy.prip.token.dto.TokenResponseDto;
import com.ssafy.prip.token.infrastructure.TokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final JwtUtil jwtUtil;
    private final TokenRepository tokenRepository;

    // Refresh 토큰으로 새로운 액세스 토큰 발급
    public TokenResponseDto refreshAccessToken(String refreshToken) {
        if (!jwtUtil.validateRefreshToken(refreshToken)) {
            throw new RuntimeException("Invalid refresh token");
        }

        // Redis 에서 리프레시 토큰 확인
        String email = (String) redisTemplate.opsForValue().get(refreshToken);
        if (email == null) {
            throw new RuntimeException("Refresh token expired or invalid");
        }

        // 새 액세스 토큰 발급
        String newAccessToken = jwtUtil.generateToken(email);

        return TokenResponseDto.builder()
                .accessToken(newAccessToken)
                .refreshToken(refreshToken)
                .build();
    }
}
