package com.example.timetrip.global.jwt;

import com.example.timetrip.global.auth.LoginUser;
import com.example.timetrip.global.exception.AuthException;
import com.example.timetrip.global.exception.SecurityErrorCode;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@Slf4j
@Component
public class JwtProvider {

    private final SecretKey secret;
    private final long accessExpiration;
    private final long refreshExpiration;

    public JwtProvider(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.token.access-expiration-time}") long accessExpiration,
            @Value("${jwt.token.refresh-expiration-time}") long refreshExpiration) {
        this.secret = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessExpiration = accessExpiration;
        this.refreshExpiration = refreshExpiration;
    }

    public String createAccessToken(LoginUser user) {
        return createToken(user, accessExpiration);
    }

    public String createRefreshToken(LoginUser user) {
        return createToken(user, refreshExpiration);
    }

    private String createToken(LoginUser user, long expiration) {
        Instant issuedAt = Instant.now();
        Instant expiredAt = issuedAt.plusMillis(expiration);

        return Jwts.builder()
                .header().add("alg", "HS256").add("typ", "JWT").and()
                .subject(user.getLoginId())
                .claim("id", user.getId())
                .issuedAt(Date.from(issuedAt))
                .expiration(Date.from(expiredAt))
                .signWith(secret)
                .compact();
    }

    public boolean isValid(String token) {
        try {
            Jws<Claims> claims = getClaims(token);
            return claims.getPayload().getExpiration().after(Date.from(Instant.now()));
        } catch (JwtException e) {
            log.error(e.getMessage());
            return false;
        } catch (Exception e) {
            log.error("{}: 토큰이 유효하지 않습니다.", e.getMessage());
            return false;
        }
    }

    // 토큰 검증 실패 사유를 구분해서 반환한다 (유효한 토큰이면 null).
    public SecurityErrorCode resolveErrorCode(String token) {
        try {
            Jwts.parser()
                    .clockSkewSeconds(60)
                    .verifyWith(secret)
                    .build()
                    .parseSignedClaims(token);
            return null;
        } catch (ExpiredJwtException e) {
            return SecurityErrorCode.EXPIRED_TOKEN;
        } catch (UnsupportedJwtException e) {
            return SecurityErrorCode.UNSUPPORTED_TOKEN;
        } catch (JwtException | IllegalArgumentException e) {
            return SecurityErrorCode.INVALID_TOKEN;
        }
    }

    public Jws<Claims> getClaims(String token) {
        try {
            return Jwts.parser()
                    .clockSkewSeconds(60)
                    .verifyWith(secret)
                    .build()
                    .parseSignedClaims(token);
        } catch (JwtException e) {
            log.error("JWT {} 오류: {}", e.getClass(), e.getMessage());
            throw new AuthException(SecurityErrorCode.INVALID_TOKEN);
        }
    }

    public Long getUserId(String token) {
        return getClaims(token).getPayload().get("id", Long.class);
    }

    public String getLoginId(String token) {
        return getClaims(token).getPayload().getSubject();
    }

    // 토큰의 남은 만료 시간 반환 (블랙리스트 TTL 계산용)
    public Duration getRemainingExpiration(String token) {
        Date expiration = getClaims(token).getPayload().getExpiration();
        long remaining = expiration.getTime() - System.currentTimeMillis();
        return Duration.ofMillis(Math.max(0, remaining));
    }
}
