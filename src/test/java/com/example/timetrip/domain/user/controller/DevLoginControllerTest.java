package com.example.timetrip.domain.user.controller;

import com.example.timetrip.domain.user.dto.UserRequestDTO;
import com.example.timetrip.domain.user.dto.UserResponseDTO;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.service.command.ReviewAccountRegistry;
import com.example.timetrip.domain.user.service.command.UserCommandService;
import com.example.timetrip.global.exception.AuthException;
import com.example.timetrip.global.exception.SecurityErrorCode;
import com.example.timetrip.global.jwt.ReviewLoginRateLimiter;
import com.example.timetrip.global.oauth2.userinfo.OAuth2UserInfo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DevLoginControllerTest {

    @Mock
    private UserCommandService userCommandService;
    @Mock
    private ReviewAccountRegistry reviewAccountRegistry;
    @Mock
    private ReviewLoginRateLimiter reviewLoginRateLimiter;

    @InjectMocks
    private DevLoginController devLoginController;

    private final ReviewAccountRegistry.ReviewAccount reviewerAccount =
            new ReviewAccountRegistry.ReviewAccount("correct-pw", "playreview@timetrip.local");

    @Test
    void loginWithDev_succeedsWithCorrectCredentials() {
        when(reviewLoginRateLimiter.isBlocked("reviewer")).thenReturn(false);
        when(reviewAccountRegistry.find("reviewer")).thenReturn(java.util.Optional.of(reviewerAccount));
        when(userCommandService.login(any(OAuth2UserInfo.class), eq(User.Provider.DEV)))
                .thenReturn(new UserResponseDTO.LoginResponse("access", "refresh"));

        var response = devLoginController.loginWithDev(new UserRequestDTO.DevLoginRequest("reviewer", "correct-pw"));

        assertThat(response.getResult().accessToken()).isEqualTo("access");
        verify(userCommandService).login(
                argThat(info -> info.getProviderId().equals("playreview@timetrip.local")),
                eq(User.Provider.DEV));
        verify(reviewLoginRateLimiter).reset("reviewer");
        verify(reviewLoginRateLimiter, never()).recordFailure(any());
    }

    @Test
    void loginWithDev_throwsOnWrongPassword() {
        when(reviewLoginRateLimiter.isBlocked("reviewer")).thenReturn(false);
        when(reviewAccountRegistry.find("reviewer")).thenReturn(java.util.Optional.of(reviewerAccount));

        assertThatThrownBy(() -> devLoginController.loginWithDev(
                new UserRequestDTO.DevLoginRequest("reviewer", "wrong-pw")))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.INVALID_REVIEW_LOGIN_CREDENTIALS);

        verify(reviewLoginRateLimiter).recordFailure("reviewer");
        verify(userCommandService, never()).login(any(), any());
    }

    @Test
    void loginWithDev_throwsOnUnknownLoginId_andRateLimitsSharedUnknownBucketNotTheArbitraryLoginId() {
        when(reviewLoginRateLimiter.isBlocked("__unknown__")).thenReturn(false);
        when(reviewAccountRegistry.find("nobody")).thenReturn(java.util.Optional.empty());

        assertThatThrownBy(() -> devLoginController.loginWithDev(
                new UserRequestDTO.DevLoginRequest("nobody", "anything")))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.INVALID_REVIEW_LOGIN_CREDENTIALS);

        // 등록되지 않은 loginId 그대로로 Redis 키를 만들지 않고, 공용 버킷으로만 rate limit이 걸려야 한다.
        verify(reviewLoginRateLimiter).recordFailure("__unknown__");
        verify(reviewLoginRateLimiter, never()).recordFailure("nobody");
        verify(userCommandService, never()).login(any(), any());
    }

    @Test
    void loginWithDev_throwsWhenRateLimited() {
        when(reviewAccountRegistry.find("reviewer")).thenReturn(java.util.Optional.of(reviewerAccount));
        when(reviewLoginRateLimiter.isBlocked("reviewer")).thenReturn(true);

        assertThatThrownBy(() -> devLoginController.loginWithDev(
                new UserRequestDTO.DevLoginRequest("reviewer", "correct-pw")))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.REVIEW_LOGIN_TOO_MANY_ATTEMPTS);

        verify(userCommandService, never()).login(any(), any());
    }

    @Test
    void loginWithDev_throwsWhenLoginIdBlank() {
        assertThatThrownBy(() -> devLoginController.loginWithDev(
                new UserRequestDTO.DevLoginRequest("", "correct-pw")))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.INVALID_REVIEW_LOGIN_CREDENTIALS);

        verify(userCommandService, never()).login(any(), any());
    }
}
