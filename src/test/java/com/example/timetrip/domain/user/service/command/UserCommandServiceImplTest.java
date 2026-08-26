package com.example.timetrip.domain.user.service.command;

import com.example.timetrip.domain.user.dto.UserResponseDTO;
import com.example.timetrip.domain.user.entity.User;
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
    void withdraw_unlinksKakaoAndHardDeletesAndLogsOut() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(jwtProvider.getRemainingExpiration("access-token")).thenReturn(Duration.ofMinutes(10));

        userCommandService.withdraw(1L, "access-token");

        verify(socialLoginClient).unlinkKakao("kakao-1");
        verify(userWithdrawalCleanupService).deleteUserContent(1L);
        verify(userRepository).delete(user);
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
        verify(userRepository).delete(googleUser);
    }

    @Test
    void withdrawByProvider_unlinksKakaoAndHardDeletesAndClearsRefreshToken() {
        when(userRepository.findByProviderAndProviderId(User.Provider.KAKAO, "kakao-1"))
                .thenReturn(Optional.of(user));

        userCommandService.withdrawByProvider(User.Provider.KAKAO, "kakao-1");

        verify(socialLoginClient).unlinkKakao("kakao-1");
        verify(userWithdrawalCleanupService).deleteUserContent(1L);
        verify(userRepository).delete(user);
        verify(refreshTokenRepository).delete(1L);
        verify(blacklistTokenRepository, never()).save(any(), any());
    }

    @Test
    void withdrawByProvider_throwsWhenAccountNotFound() {
        when(userRepository.findByProviderAndProviderId(User.Provider.KAKAO, "unknown"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> userCommandService.withdrawByProvider(User.Provider.KAKAO, "unknown"))
                .isInstanceOf(UserException.class);

        verify(userWithdrawalCleanupService, never()).deleteUserContent(any());
    }

    @Test
    void saveOrUpdate_createsFreshAccountAfterWithdrawal() {
        // 탈퇴 시 user row가 하드 삭제되므로, 같은 소셜 계정으로 다시 로그인하면
        // findByProviderAndProviderId가 아무것도 못 찾고 완전히 새 계정이 생성된다.
        when(userRepository.findByProviderAndProviderId(User.Provider.KAKAO, "kakao-1"))
                .thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User result = userCommandService.saveOrUpdate(new DevOAuth2UserInfo("kakao-1"), User.Provider.KAKAO);

        assertThat(result.getProviderId()).isEqualTo("kakao-1");
        verify(userRepository).save(any(User.class));
    }
}
