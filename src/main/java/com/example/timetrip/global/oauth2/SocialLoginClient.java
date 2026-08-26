package com.example.timetrip.global.oauth2;

import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.exception.AuthException;
import com.example.timetrip.global.exception.SecurityErrorCode;
import com.example.timetrip.global.oauth2.userinfo.GoogleOAuth2UserInfo;
import com.example.timetrip.global.oauth2.userinfo.KakaoOAuth2UserInfo;
import com.example.timetrip.global.oauth2.userinfo.OAuth2UserInfo;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.util.UriComponentsBuilder;

import java.security.GeneralSecurityException;
import java.time.Duration;
import java.util.Collections;
import java.util.Map;

// 앱이 카카오/구글 SDK로 직접 받은 토큰(카카오는 accessToken, 구글 로그인은 idToken, 구글 웹 탈퇴는 accessToken)을
// 각 provider의 사용자 정보 API에 검증하는 진입점.
@Slf4j
@Component
public class SocialLoginClient {

    private static final Duration TIMEOUT = Duration.ofSeconds(5);
    private static final String KAKAO_USER_INFO_URI = "https://kapi.kakao.com/v2/user/me";
    private static final String KAKAO_TOKEN_INFO_URI = "https://kapi.kakao.com/v1/user/access_token_info";
    private static final String KAKAO_UNLINK_URI = "https://kapi.kakao.com/v1/user/unlink";
    private static final String GOOGLE_USER_INFO_URI = "https://www.googleapis.com/oauth2/v3/userinfo";
    private static final String GOOGLE_TOKEN_INFO_URI = "https://oauth2.googleapis.com/tokeninfo";

    private final WebClient webClient = WebClient.create();

    @Value("${oauth2.google.client-id}")
    private String googleClientId;

    @Value("${oauth2.kakao.app-id}")
    private String kakaoAppId;

    @Value("${oauth2.kakao.admin-key}")
    private String kakaoAdminKey;

    // 구글 idToken(JWT) 서명을 구글 공개키로 로컬 검증한다 (네트워크 호출 없이, 공개키는 라이브러리가 내부적으로 캐싱/갱신).
    // aud/iss/exp도 이 verifier가 함께 검증해준다.
    private GoogleIdTokenVerifier googleIdTokenVerifier;

    @PostConstruct
    private void initGoogleIdTokenVerifier() {
        googleIdTokenVerifier = new GoogleIdTokenVerifier.Builder(new NetHttpTransport(), GsonFactory.getDefaultInstance())
                .setAudience(Collections.singletonList(googleClientId))
                .build();
    }

    public OAuth2UserInfo fetchUserInfo(User.Provider provider, String accessToken) {
        if (provider == User.Provider.GOOGLE) {
            verifyGoogleAudience(accessToken);
        } else if (provider == User.Provider.KAKAO) {
            verifyKakaoAppId(accessToken);
        }

        String uri = switch (provider) {
            case KAKAO -> KAKAO_USER_INFO_URI;
            case GOOGLE -> GOOGLE_USER_INFO_URI;
            case DEV -> throw new AuthException(SecurityErrorCode.INVALID_SOCIAL_TOKEN);
        };

        Map<String, Object> attributes = requestUserInfo(provider, uri, accessToken);

        if (attributes == null) {
            throw new AuthException(SecurityErrorCode.INVALID_SOCIAL_TOKEN);
        }

        return switch (provider) {
            case KAKAO -> new KakaoOAuth2UserInfo(attributes);
            case GOOGLE -> new GoogleOAuth2UserInfo(attributes);
            case DEV -> throw new AuthException(SecurityErrorCode.INVALID_SOCIAL_TOKEN);
        };
    }

    // 구글 로그인(앱) 전용. idToken은 GoogleSignin.configure({webClientId})에 넣은 값이 aud로 고정되어
    // accessToken(서명 SHA-1로 자동 매칭되는 Android 클라이언트 기준이라 aud가 플랫폼/서명키마다 달라짐)보다 안정적이다.
    // GoogleIdTokenVerifier가 서명/aud/iss/exp를 로컬에서 검증하고, payload에 sub/name/picture가 이미
    // 포함돼 있어(GenericJson이 Map을 구현) 별도 userinfo 호출이 필요없다.
    public OAuth2UserInfo fetchGoogleUserInfoFromIdToken(String idToken) {
        GoogleIdToken googleIdToken;
        try {
            googleIdToken = googleIdTokenVerifier.verify(idToken);
        } catch (GeneralSecurityException | java.io.IOException | IllegalArgumentException e) {
            log.warn("구글 id_token 검증 중 오류 발생", e);
            throw new AuthException(SecurityErrorCode.INVALID_SOCIAL_TOKEN);
        }

        if (googleIdToken == null) {
            log.warn("구글 id_token 서명/aud/exp 검증에 실패했습니다.");
            throw new AuthException(SecurityErrorCode.INVALID_SOCIAL_TOKEN);
        }

        return new GoogleOAuth2UserInfo(googleIdToken.getPayload());
    }

    // 구글 access token이 우리 앱(googleClientId) 앞으로 발급된 게 맞는지 확인한다.
    // 이 검증이 없으면 다른 구글 연동 앱에서 발급된 토큰도 userinfo 조회를 통과해버린다.
    // (웹 탈퇴 페이지 전용 경로 - 앱 로그인은 fetchGoogleUserInfoFromIdToken 사용)
    private void verifyGoogleAudience(String accessToken) {
        String tokenInfoUri = UriComponentsBuilder.fromUriString(GOOGLE_TOKEN_INFO_URI)
                .queryParam("access_token", accessToken)
                .build()
                .toUriString();

        Map<String, Object> tokenInfo = requestUserInfo(User.Provider.GOOGLE, tokenInfoUri, null);

        if (tokenInfo == null || !googleClientId.equals(tokenInfo.get("aud"))) {
            log.warn("구글 access token의 발급 대상(aud)이 일치하지 않습니다. 기대값: {}, 실제값: {}",
                    googleClientId, tokenInfo == null ? null : tokenInfo.get("aud"));
            throw new AuthException(SecurityErrorCode.INVALID_SOCIAL_TOKEN);
        }
    }

    // 카카오 access token이 우리 앱(kakaoAppId) 앞으로 발급된 게 맞는지 확인한다.
    // 이 검증이 없으면 다른 카카오 앱에서 발급된 토큰도 userinfo 조회를 통과해버린다.
    private void verifyKakaoAppId(String accessToken) {
        Map<String, Object> tokenInfo = requestUserInfo(User.Provider.KAKAO, KAKAO_TOKEN_INFO_URI, accessToken);

        if (tokenInfo == null || !kakaoAppId.equals(String.valueOf(tokenInfo.get("app_id")))) {
            log.warn("카카오 access token의 발급 대상(app_id)이 일치하지 않습니다.");
            throw new AuthException(SecurityErrorCode.INVALID_SOCIAL_TOKEN);
        }
    }

    // 회원탈퇴 시 카카오 계정과 앱의 연결을 서버 주도로 끊는다(Admin 키 방식).
    // 이 호출이 없으면 유저가 탈퇴해도 카카오 쪽에는 앱 연동 동의가 그대로 남는다.
    public void unlinkKakao(String providerId) {
        if (!StringUtils.hasText(kakaoAdminKey)) {
            log.warn("카카오 Admin 키가 설정되지 않아 unlink를 건너뜁니다. providerId: {}", providerId);
            return;
        }

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("target_id_type", "user_id");
        form.add("target_id", providerId);

        try {
            webClient.post()
                    .uri(KAKAO_UNLINK_URI)
                    .header("Authorization", "KakaoAK " + kakaoAdminKey)
                    .body(BodyInserters.fromFormData(form))
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                    .block(TIMEOUT);
        } catch (WebClientResponseException e) {
            log.warn("카카오 unlink 실패 - providerId: {}, status: {}", providerId, e.getStatusCode());
        }
    }

    private Map<String, Object> requestUserInfo(User.Provider provider, String uri, String bearerToken) {
        try {
            return webClient.get()
                    .uri(uri)
                    .headers(headers -> {
                        if (bearerToken != null) {
                            headers.setBearerAuth(bearerToken);
                        }
                    })
                    .retrieve()
                    .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                    .block(TIMEOUT);
        } catch (WebClientResponseException e) {
            log.warn("소셜 로그인 토큰 검증 실패 - provider: {}, status: {}", provider, e.getStatusCode());
            throw new AuthException(SecurityErrorCode.INVALID_SOCIAL_TOKEN);
        }
    }
}
