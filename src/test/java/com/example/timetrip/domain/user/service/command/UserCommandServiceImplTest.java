package com.example.timetrip.domain.user.service.command;

import com.example.timetrip.domain.user.dto.UserResponseDTO;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.exception.UserErrorCode;
import com.example.timetrip.domain.user.exception.UserException;
import com.example.timetrip.domain.user.repository.UserRepository;
import com.example.timetrip.global.exception.AuthException;
import com.example.timetrip.global.exception.SecurityErrorCode;
import com.example.timetrip.global.jwt.BlacklistTokenRepository;
import com.example.timetrip.global.jwt.JwtProvider;
import com.example.timetrip.global.jwt.RefreshTokenRepository;
import com.example.timetrip.global.oauth2.SocialLoginClient;
import com.example.timetrip.global.oauth2.userinfo.DevOAuth2UserInfo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserCommandServiceImplTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private JwtProvider jwtProvider;
    @Mock
    private RefreshTokenRepository refreshTokenRepository;
    @Mock
    private BlacklistTokenRepository blacklistTokenRepository;
    @Mock
    private SocialLoginClient socialLoginClient;
    @Mock
    private UserWithdrawalCleanupService userWithdrawalCleanupService;

    @InjectMocks
    private UserCommandServiceImpl userCommandService;

    private final User user = User.builder().id(1L).nickname("홍길동")
            .provider(User.Provider.KAKAO).providerId("kakao-1").build();

    @Test
    void reissue_throwsWhenJwtInvalid() {
        when(jwtProvider.isValid("bad-token")).thenReturn(false);

        assertThatThrownBy(() -> userCommandService.reissue("bad-token"))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.INVALID_TOKEN);

        verify(refreshTokenRepository, never()).find(any());
    }

    @Test
    void reissue_throwsWhenRedisHasNoStoredToken() {
        when(jwtProvider.isValid("old-refresh")).thenReturn(true);
        when(jwtProvider.getUserId("old-refresh")).thenReturn(1L);
        when(refreshTokenRepository.find(1L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userCommandService.reissue("old-refresh"))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.REFRESH_TOKEN_NOT_FOUND);

        verify(userRepository, never()).findById(any());
    }

    @Test
    void reissue_throwsWhenStoredTokenDiffersFromRequest() {
        when(jwtProvider.isValid("stale-refresh")).thenReturn(true);
        when(jwtProvider.getUserId("stale-refresh")).thenReturn(1L);
        when(refreshTokenRepository.find(1L)).thenReturn(Optional.of("current-refresh"));

        assertThatThrownBy(() -> userCommandService.reissue("stale-refresh"))
                .isInstanceOf(AuthException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", SecurityErrorCode.REFRESH_TOKEN_MISMATCH);

        verify(userRepository, never()).findById(any());
    }

    @Test
    void reissue_issuesNewTokensWhenStoredTokenMatches() {
        when(jwtProvider.isValid("current-refresh")).thenReturn(true);
        when(jwtProvider.getUserId("current-refresh")).thenReturn(1L);
        when(refreshTokenRepository.find(1L)).thenReturn(Optional.of("current-refresh"));
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(jwtProvider.createAccessToken(any())).thenReturn("new-access");
        when(jwtProvider.createRefreshToken(any())).thenReturn("new-refresh");

        UserResponseDTO.LoginResponse response = userCommandService.reissue("current-refresh");

        assertThat(response.accessToken()).isEqualTo("new-access");
        assertThat(response.refreshToken()).isEqualTo("new-refresh");
        verify(refreshTokenRepository).save(eq(1L), eq("new-refresh"), any(Duration.class));
    }

    @Test
    void withdraw_unlinksKakaoAndSoftDeletesAndLogsOut() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(jwtProvider.getRemainingExpiration("access-token")).thenReturn(Duration.ofMinutes(10));

        userCommandService.withdraw(1L, "access-token");

        assertThat(user.getDeletedAt()).isNotNull();
        verify(socialLoginClient).unlinkKakao("kakao-1");
        verify(userWithdrawalCleanupService).deleteUserContent(1L);
        verify(blacklistTokenRepository).save(eq("access-token"), any(Duration.class));
        verify(refreshTokenRepository).delete(1L);
    }

    @Test
    void withdraw_doesNotUnlinkForNonKakaoProvider() {
        User googleUser = User.builder().id(2L).nickname("구글유저")
                .provider(User.Provider.GOOGLE).providerId("google-1").build();
        when(userRepository.findById(2L)).thenReturn(Optional.of(googleUser));
        when(jwtProvider.getRemainingExpiration("access-token")).thenReturn(Duration.ofMinutes(10));

        userCommandService.withdraw(2L, "access-token");

        verify(socialLoginClient, never()).unlinkKakao(any());
    }

    @Test
    void saveOrUpdate_reactivatesWithdrawnUserWithinGracePeriod() {
        User withdrawnUser = User.builder().id(1L).nickname("홍길동")
                .provider(User.Provider.KAKAO).providerId("kakao-1")
                .deletedAt(LocalDateTime.now().minusDays(10))
                .build();
        when(userRepository.findByProviderAndProviderId(User.Provider.KAKAO, "kakao-1"))
                .thenReturn(Optional.of(withdrawnUser));

        User result = userCommandService.saveOrUpdate(new DevOAuth2UserInfo("kakao-1"), User.Provider.KAKAO);

        assertThat(result.getDeletedAt()).isNull();
    }

    @Test
    void saveOrUpdate_throwsWhenGracePeriodExpired() {
        User withdrawnUser = User.builder().id(1L).nickname("홍길동")
                .provider(User.Provider.KAKAO).providerId("kakao-1")
                .deletedAt(LocalDateTime.now().minusDays(31))
                .build();
        when(userRepository.findByProviderAndProviderId(User.Provider.KAKAO, "kakao-1"))
                .thenReturn(Optional.of(withdrawnUser));

        assertThatThrownBy(() -> userCommandService.saveOrUpdate(
                new DevOAuth2UserInfo("kakao-1"), User.Provider.KAKAO))
                .isInstanceOf(UserException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", UserErrorCode.WITHDRAWAL_GRACE_PERIOD_EXPIRED);
    }
}
