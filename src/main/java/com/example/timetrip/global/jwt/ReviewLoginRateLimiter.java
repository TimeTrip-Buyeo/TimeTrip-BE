package com.example.timetrip.global.jwt;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;

// 리뷰용 고정 계정 로그인(/users/dev)의 아이디별 실패 시도 rate limit.
// Redis 장애 시에는 rate limit을 걸지 못하더라도 리뷰어 로그인 자체는 막지 않도록 fail-open 처리한다.
@Slf4j
@Repository
@RequiredArgsConstructor
public class ReviewLoginRateLimiter {

    private static final String KEY_PREFIX = "review-login:fail:";
    private static final int MAX_ATTEMPTS = 5;
    private static final Duration BLOCK_WINDOW = Duration.ofMinutes(10);

    private final StringRedisTemplate redisTemplate;

    public boolean isBlocked(String loginId) {
        try {
            String value = redisTemplate.opsForValue().get(key(loginId));
            return value != null && Integer.parseInt(value) >= MAX_ATTEMPTS;
        } catch (DataAccessException e) {
            log.warn("리뷰 로그인 rate limit 조회 중 Redis 오류 발생 - fail-open으로 통과시킵니다.", e);
            return false;
        }
    }

    public void recordFailure(String loginId) {
        try {
            Long count = redisTemplate.opsForValue().increment(key(loginId));
            if (count != null && count == 1L) {
                redisTemplate.expire(key(loginId), BLOCK_WINDOW);
            }
        } catch (DataAccessException e) {
            log.warn("리뷰 로그인 실패 카운트 기록 중 Redis 오류 발생", e);
        }
    }

    public void reset(String loginId) {
        try {
            redisTemplate.delete(key(loginId));
        } catch (DataAccessException e) {
            log.warn("리뷰 로그인 실패 카운트 초기화 중 Redis 오류 발생", e);
        }
    }

    private String key(String loginId) {
        return KEY_PREFIX + loginId;
    }
}
