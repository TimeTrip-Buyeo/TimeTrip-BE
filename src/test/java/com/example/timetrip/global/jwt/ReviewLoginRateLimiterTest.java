package com.example.timetrip.global.jwt;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReviewLoginRateLimiterTest {

    @Mock
    private StringRedisTemplate redisTemplate;
    @Mock
    private ValueOperations<String, String> valueOperations;

    @InjectMocks
    private ReviewLoginRateLimiter rateLimiter;

    @Test
    void isBlocked_falseWhenNoFailuresRecorded() {
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        when(valueOperations.get("review-login:fail:reviewer")).thenReturn(null);

        assertThat(rateLimiter.isBlocked("reviewer")).isFalse();
    }

    @Test
    void isBlocked_trueAtMaxAttempts() {
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        when(valueOperations.get("review-login:fail:reviewer")).thenReturn("5");

        assertThat(rateLimiter.isBlocked("reviewer")).isTrue();
    }

    @Test
    void recordFailure_setsExpirationOnlyOnFirstFailure() {
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        when(valueOperations.increment("review-login:fail:reviewer")).thenReturn(1L);

        rateLimiter.recordFailure("reviewer");

        verify(redisTemplate).expire(eq("review-login:fail:reviewer"), any(Duration.class));
    }

    @Test
    void recordFailure_doesNotResetExpirationOnSubsequentFailures() {
        when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        when(valueOperations.increment("review-login:fail:reviewer")).thenReturn(2L);

        rateLimiter.recordFailure("reviewer");

        verify(redisTemplate, never()).expire(eq("review-login:fail:reviewer"), any(Duration.class));
    }

    @Test
    void reset_deletesTheCounterKey() {
        rateLimiter.reset("reviewer");

        verify(redisTemplate).delete("review-login:fail:reviewer");
    }

    @Test
    void isBlocked_failsOpenWhenRedisIsDown() {
        when(redisTemplate.opsForValue()).thenThrow(new RedisConnectionFailureException("down"));

        assertThat(rateLimiter.isBlocked("reviewer")).isFalse();
    }

    @Test
    void recordFailure_doesNotThrowWhenRedisIsDown() {
        when(redisTemplate.opsForValue()).thenThrow(new RedisConnectionFailureException("down"));

        rateLimiter.recordFailure("reviewer");
    }

    @Test
    void reset_doesNotThrowWhenRedisIsDown() {
        org.mockito.Mockito.doThrow(new RedisConnectionFailureException("down"))
                .when(redisTemplate).delete("review-login:fail:reviewer");

        rateLimiter.reset("reviewer");
    }
}
