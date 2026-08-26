package com.example.timetrip.global.oauth2;

import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.exception.AuthException;
import com.example.timetrip.global.exception.SecurityErrorCode;
import com.example.timetrip.global.oauth2.userinfo.OAuth2UserInfo;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.security.GeneralSecurityException;
import java.time.Duration;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings("unchecked")
class SocialLoginClientTest {

    private static final String KAKAO_TOKEN_INFO_URI = "https://kapi.kakao.com/v1/user/access_token_info";
    private static final String KAKAO_USER_INFO_URI = "https://kapi.kakao.com/v2/user/me";
    private static final String GOOGLE_TOKEN_INFO_URI = "https://oauth2.googleapis.com/tokeninfo";
    private static final String GOOGLE_USER_INFO_URI = "https://www.googleapis.com/oauth2/v3/userinfo";
    private static final String CONFIGURED_APP_ID = "1234567";
    private static final String CONFIGURED_GOOGLE_CLIENT_ID = "google-client-id";

    @Mock
    private WebClient webClient;
    @Mock
    private WebClient.RequestHeadersUriSpec uriSpec;
    @Mock
    private WebClient.RequestHeadersSpec tokenInfoSpec;
    @Mock
    private WebClient.RequestHeadersSpec userInfoSpec;
    @Mock
    private WebClient.ResponseSpec tokenInfoResponseSpec;
    @Mock
    private WebClient.ResponseSpec userInfoResponseSpec;
    @Mock
    private Mono<Map<String, Object>> tokenInfoMono;
    @Mock
    private Mono<Map<String, Object>> userInfoMono;
    @Mock
    private GoogleIdTokenVerifier googleIdTokenVerifier;

    private SocialLoginClient socialLoginClient;

    @BeforeEach
    void setUp() {
        socialLoginClient = new SocialLoginClient();
        ReflectionTestUtils.setField(socialLoginClient, "webClient", webClient);
        ReflectionTestUtils.setField(socialLoginClient, "kakaoAppId", CONFIGURED_APP_ID);
        ReflectionTestUtils.setField(socialLoginClient, "googleClientId", CONFIGURED_GOOGLE_CLIENT_ID);
        ReflectionTestUtils.setField(socialLoginClient, "googleIdTokenVerifier", googleIdTokenVerifier);

        lenient().when(webClient.get()).thenReturn(uriSpec);
    }

    private void stubTokenInfoCall(Map<String, Object> result) {
        when(uriSpec.uri(KAKAO_TOKEN_INFO_URI)).thenReturn(tokenInfoSpec);
        when(tokenInfoSpec.headers(any())).thenReturn(tokenInfoSpec);
        when(tokenInfoSpec.retrieve()).thenReturn(tokenInfoResponseSpec);
        when(tokenInfoResponseSpec.bodyToMono(any(ParameterizedTypeReference.class))).thenReturn(tokenInfoMono);
        when(tokenInfoMono.block(any(Duration.class))).thenReturn(result);
    }

    private void stubTokenInfoCallThrows(WebClientResponseException exception) {
        when(uriSpec.uri(KAKAO_TOKEN_INFO_URI)).thenReturn(tokenInfoSpec);
        when(tokenInfoSpec.headers(any())).thenReturn(tokenInfoSpec);
        when(tokenInfoSpec.retrieve()).thenReturn(tokenInfoResponseSpec);
        when(tokenInfoResponseSpec.bodyToMono(any(ParameterizedTypeReference.class))).thenReturn(tokenInfoMono);
        when(tokenInfoMono.block(any(Duration.class))).thenThrow(exception);
    }

    private void stubUserInfoCall(Map<String, Object> result) {
        when(uriSpec.uri(KAKAO_USER_INFO_URI)).thenReturn(userInfoSpec);
        when(userInfoSpec.headers(any())).thenReturn(userInfoSpec);
        when(userInfoSpec.retrieve()).thenReturn(userInfoResponseSpec);
        when(userInfoResponseSpec.bodyToMono(any(ParameterizedTypeReference.class))).thenReturn(userInfoMono);
        when(userInfoMono.block(any(Duration.class))).thenReturn(result);
    }

    private void stubGoogleTokenInfoCall(String accessToken, Map<String, Object> result) {
        when(uriSpec.uri(GOOGLE_TOKEN_INFO_URI + "?access_token=" + accessToken)).thenReturn(tokenInfoSpec);
        when(tokenInfoSpec.headers(any())).thenReturn(tokenInfoSpec);
        when(tokenInfoSpec.retrieve()).thenReturn(tokenInfoResponseSpec);
        when(tokenInfoResponseSpec.bodyToMono(any(ParameterizedTypeReference.class))).thenReturn(tokenInfoMono);
        when(tokenInfoMono.block(any(Duration.class))).thenReturn(result);
    }

    private void stubGoogleUserInfoCall(Map<String, Object> result) {
        when(uriSpec.uri(GOOGLE_USER_INFO_URI)).thenReturn(userInfoSpec);
        when(userInfoSpec.headers(any())).thenReturn(userInfoSpec);
        when(userInfoSpec.retrieve()).thenReturn(userInfoResponseSpec);
        when(userInfoResponseSpec.bodyToMono(any(ParameterizedTypeReference.class))).thenReturn(userInfoMono);
        when(userInfoMono.block(any(Duration.class))).thenReturn(result);
    }

    private GoogleIdToken.Payload payloadOf(String sub, String name, String picture) {
        GoogleIdToken.Payload payload = new GoogleIdToken.Payload();
        payload.setSubject(sub);
        payload.set("name", name);
        payload.set("picture", picture);
        return payload;
    }

    @Test
    void fetchUserInfo_kakao_success_whenAppIdMatches() {
        stubTokenInfoCall(Map.of("app_id", 1234567));
        stubUserInfoCall(Map.of(
                "id", 999,
                "kakao_account", Map.of("profile", Map.of(
                        "nickname", "홍길동",
                        "profile_image_url", "http://img.example/1.png"))
        ));

        OAuth2UserInfo result = socialLoginClient.fetchUserInfo(User.Provider.KAKAO, "test-token");

        assertThat(result.getProviderId()).isEqualTo("999");
        assertThat(result.getNickname()).isEqualTo("홍길동");
        assertThat(result.getProfileImageUrl()).isEqualTo("http://img.example/1.png");
    }

    @Test
    void fetchUserInfo_kakao_throwsWhenAppIdMismatches() {
        stubTokenInfoCall(Map.of("app_id", 9999999));

        assertThatThrownBy(() -> socialLoginClient.fetchUserInfo(User.Provider.KAKAO, "test-token"))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.INVALID_SOCIAL_TOKEN);

        verify(uriSpec, never()).uri(KAKAO_USER_INFO_URI);
    }

    @Test
    void fetchUserInfo_kakao_throwsWhenTokenInfoCallFails() {
        stubTokenInfoCallThrows(WebClientResponseException.create(401, "Unauthorized", null, null, null));

        assertThatThrownBy(() -> socialLoginClient.fetchUserInfo(User.Provider.KAKAO, "expired-or-invalid-token"))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.INVALID_SOCIAL_TOKEN);

        verify(uriSpec, never()).uri(KAKAO_USER_INFO_URI);
    }

    @Test
    void fetchUserInfo_google_success_whenAudMatches() {
        stubGoogleTokenInfoCall("test-token", Map.of("aud", CONFIGURED_GOOGLE_CLIENT_ID));
        stubGoogleUserInfoCall(Map.of("sub", "999", "name", "홍길동", "picture", "http://img.example/1.png"));

        OAuth2UserInfo result = socialLoginClient.fetchUserInfo(User.Provider.GOOGLE, "test-token");

        assertThat(result.getProviderId()).isEqualTo("999");
    }

    @Test
    void fetchUserInfo_google_throwsWhenAudMismatches() {
        stubGoogleTokenInfoCall("test-token", Map.of("aud", "some-other-client-id"));

        assertThatThrownBy(() -> socialLoginClient.fetchUserInfo(User.Provider.GOOGLE, "test-token"))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.INVALID_SOCIAL_TOKEN);

        verify(uriSpec, never()).uri(GOOGLE_USER_INFO_URI);
    }

    @Test
    void fetchGoogleUserInfoFromIdToken_success_whenVerified() throws GeneralSecurityException, java.io.IOException {
        GoogleIdToken googleIdToken = mock(GoogleIdToken.class);
        when(googleIdToken.getPayload()).thenReturn(payloadOf("999", "홍길동", "http://img.example/1.png"));
        when(googleIdTokenVerifier.verify("id-token")).thenReturn(googleIdToken);

        OAuth2UserInfo result = socialLoginClient.fetchGoogleUserInfoFromIdToken("id-token");

        assertThat(result.getProviderId()).isEqualTo("999");
        assertThat(result.getNickname()).isEqualTo("홍길동");
        assertThat(result.getProfileImageUrl()).isEqualTo("http://img.example/1.png");
        verify(webClient, never()).get();
    }

    @Test
    void fetchGoogleUserInfoFromIdToken_throwsWhenVerificationFails() throws GeneralSecurityException, java.io.IOException {
        when(googleIdTokenVerifier.verify("id-token")).thenReturn(null);

        assertThatThrownBy(() -> socialLoginClient.fetchGoogleUserInfoFromIdToken("id-token"))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.INVALID_SOCIAL_TOKEN);
    }

    @Test
    void fetchGoogleUserInfoFromIdToken_throwsWhenVerifierErrors() throws GeneralSecurityException, java.io.IOException {
        when(googleIdTokenVerifier.verify("id-token")).thenThrow(new GeneralSecurityException("boom"));

        assertThatThrownBy(() -> socialLoginClient.fetchGoogleUserInfoFromIdToken("id-token"))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.INVALID_SOCIAL_TOKEN);
    }
}
