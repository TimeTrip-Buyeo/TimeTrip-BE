package com.example.timetrip.global.oauth2;

import com.example.timetrip.global.jwt.JwtProvider;
import com.example.timetrip.global.jwt.RefreshTokenRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private static final Duration REFRESH_TOKEN_TTL = Duration.ofDays(7);

    private final JwtProvider jwtProvider;
    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${oauth2.redirect-uri}")
    private String redirectUri;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        CustomOAuth2User oAuth2User = (CustomOAuth2User) authentication.getPrincipal();

        String accessToken = jwtProvider.createAccessToken(oAuth2User);
        String refreshToken = jwtProvider.createRefreshToken(oAuth2User);

        refreshTokenRepository.save(oAuth2User.getId(), refreshToken, REFRESH_TOKEN_TTL);

        // JWT 발급 후 세션 무효화 - OAuth2 인증 정보가 세션에 남지 않도록
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        // 테스트용: /home 페이지로 리다이렉트 (닉네임, userId 쿼리파라미터로 전달)
        // 프론트 연동 후 아래로 교체:
        // String targetUrl = UriComponentsBuilder.fromUriString(redirectUri)
        //         .queryParam("accessToken", accessToken)
        //         .queryParam("refreshToken", refreshToken)
        //         .build().toUriString();
        String encodedNickname = URLEncoder.encode(oAuth2User.getName(), StandardCharsets.UTF_8);
        String targetUrl = "/home?nickname=" + encodedNickname
                + "&userId=" + oAuth2User.getId()
                + "&accessToken=" + accessToken
                + "&refreshToken=" + refreshToken;

        response.setStatus(HttpServletResponse.SC_FOUND);
        response.setHeader("Location", targetUrl);
    }
}
