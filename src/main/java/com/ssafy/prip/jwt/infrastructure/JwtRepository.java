package com.ssafy.prip.jwt.infrastructure;

import com.ssafy.prip.jwt.application.JwtProvider;
import java.util.concurrent.TimeUnit;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Repository;

@Repository
public class JwtRepository {
    private final String REFRESH_TOKEN_PREFIX = "refreshToken:";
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

    public void delete(Long userId) {
        redisTemplate.delete(REFRESH_TOKEN_PREFIX + userId);
    }

    public String findById(Long userId) {
        return valueOperations.get(REFRESH_TOKEN_PREFIX + userId);
    }

    public void deleteById(Long userId) {
        redisTemplate.delete(REFRESH_TOKEN_PREFIX + userId);
    }

}
