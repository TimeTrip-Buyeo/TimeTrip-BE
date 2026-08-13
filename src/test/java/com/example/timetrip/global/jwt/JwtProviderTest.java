package com.example.timetrip.global.jwt;

import com.example.timetrip.global.auth.LoginUser;
import com.example.timetrip.global.exception.SecurityErrorCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class JwtProviderTest {

    private static final String SECRET = "test-jwt-secret-key-at-least-32-bytes-long!!";

    private JwtProvider jwtProvider;
    private LoginUser loginUser;

    @BeforeEach
    void setUp() {
        jwtProvider = new JwtProvider(SECRET, 60_000L, 60_000L);
        loginUser = new LoginUser() {
            @Override
            public Long getId() {
                return 1L;
            }

            @Override
            public String getLoginId() {
                return "KAKAO_1";
            }
        };
    }

    @Test
    void resolveErrorCode_returnsNullForValidToken() {
        String token = jwtProvider.createAccessToken(loginUser);

        assertThat(jwtProvider.resolveErrorCode(token)).isNull();
    }

    @Test
    void resolveErrorCode_returnsExpiredTokenForExpiredJwt() {
        JwtProvider expiredIssuer = new JwtProvider(SECRET, -120_000L, -120_000L);
        String expiredToken = expiredIssuer.createAccessToken(loginUser);

        assertThat(jwtProvider.resolveErrorCode(expiredToken)).isEqualTo(SecurityErrorCode.EXPIRED_TOKEN);
    }

    @Test
    void resolveErrorCode_returnsInvalidTokenForMalformedString() {
        assertThat(jwtProvider.resolveErrorCode("not-a-jwt")).isEqualTo(SecurityErrorCode.INVALID_TOKEN);
    }

    @Test
    void resolveErrorCode_returnsInvalidTokenForTamperedSignature() {
        JwtProvider otherIssuer = new JwtProvider("another-jwt-secret-key-at-least-32-bytes!!", 60_000L, 60_000L);
        String tokenFromOtherSecret = otherIssuer.createAccessToken(loginUser);

        assertThat(jwtProvider.resolveErrorCode(tokenFromOtherSecret)).isEqualTo(SecurityErrorCode.INVALID_TOKEN);
    }

    @Test
    void getUserId_extractsIdClaim() {
        String token = jwtProvider.createAccessToken(loginUser);

        assertThat(jwtProvider.getUserId(token)).isEqualTo(1L);
    }
}
