package com.example.timetrip.global.jwt;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;

// 리뷰용 고정 계정 로그인(/users/dev)의 아이디별 실패 시도 rate limit.
@Repository
@RequiredArgsConstructor
public class ReviewLoginRateLimiter {

    private static final String KEY_PREFIX = "review-login:fail:";
    private static final int MAX_ATTEMPTS = 5;
    private static final Duration BLOCK_WINDOW = Duration.ofMinutes(10);

    private final StringRedisTemplate redisTemplate;

    public boolean isBlocked(String loginId) {
        String value = redisTemplate.opsForValue().get(key(loginId));
        return value != null && Integer.parseInt(value) >= MAX_ATTEMPTS;
    }

    public void recordFailure(String loginId) {
        Long count = redisTemplate.opsForValue().increment(key(loginId));
        if (count != null && count == 1L) {
            redisTemplate.expire(key(loginId), BLOCK_WINDOW);
        }
    }

    public void reset(String loginId) {
        redisTemplate.delete(key(loginId));
    }

    private String key(String loginId) {
        return KEY_PREFIX + loginId;
    }
}
