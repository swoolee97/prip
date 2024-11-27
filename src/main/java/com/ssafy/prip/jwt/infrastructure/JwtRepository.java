package com.ssafy.prip.jwt.infrastructure;

import com.ssafy.prip.jwt.application.JwtProvider;
import com.ssafy.prip.mail.dto.CheckCodeDTO;
import java.util.concurrent.TimeUnit;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Repository;

@Repository
public class JwtRepository {
    private final String REFRESH_TOKEN_PREFIX = "refreshToken:";
    private final int VERIFICATION_EXPIRE = 60 * 3;
    private final String VERIFICATION_PREFIX = "verificationEmail:";
    private final RedisTemplate<String, String> redisTemplate;
    private final ValueOperations<String, String> valueOperations;

    public JwtRepository(final RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.valueOperations = redisTemplate.opsForValue();
    }

    public void save(Long userId, String refreshToken) {
        valueOperations.set(REFRESH_TOKEN_PREFIX + userId, refreshToken);
        redisTemplate.expire(REFRESH_TOKEN_PREFIX + userId, JwtProvider.REFRESH_TOKEN_EXPIRE, TimeUnit.SECONDS);
    }

    public String findById(Long userId) {
        return valueOperations.get(REFRESH_TOKEN_PREFIX + userId);
    }

    public void deleteById(Long userId) {
        redisTemplate.delete(REFRESH_TOKEN_PREFIX + userId);
    }

    public void delete(String email) {
        redisTemplate.delete(VERIFICATION_PREFIX + email);
    }

    public String findCodeByEmailAndRandomCode(CheckCodeDTO checkCodeDTO) {
        return valueOperations.get(VERIFICATION_PREFIX + checkCodeDTO.getEmail());
    }
}
