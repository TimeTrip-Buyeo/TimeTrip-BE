package com.example.timetrip.domain.user.service.command;

import com.example.timetrip.domain.user.dto.UserResponseDTO;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.repository.UserRepository;
import com.example.timetrip.domain.user.exception.UserErrorCode;
import com.example.timetrip.domain.user.exception.UserException;
import com.example.timetrip.global.exception.AuthException;
import com.example.timetrip.global.exception.SecurityErrorCode;
import com.example.timetrip.global.jwt.BlacklistTokenRepository;
import com.example.timetrip.global.jwt.JwtProvider;
import com.example.timetrip.global.jwt.RefreshTokenRepository;
import com.example.timetrip.global.oauth2.CustomOAuth2User;
import com.example.timetrip.global.oauth2.SocialLoginClient;
import com.example.timetrip.global.oauth2.userinfo.OAuth2UserInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class UserCommandServiceImpl implements UserCommandService {

    private static final Duration REFRESH_TOKEN_TTL = Duration.ofDays(7);

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;
    private final RefreshTokenRepository refreshTokenRepository;
    private final BlacklistTokenRepository blacklistTokenRepository;
    private final SocialLoginClient socialLoginClient;
    private final UserWithdrawalCleanupService userWithdrawalCleanupService;

    @Override
    public User saveOrUpdate(OAuth2UserInfo userInfo, User.Provider provider) {
        return userRepository.findByProviderAndProviderId(provider, userInfo.getProviderId())
                .map(user -> {
                    user.updateProfile(userInfo.getNickname(), userInfo.getProfileImageUrl());
                    user.updateLastLoginAt();
                    return user;
                })
                .orElseGet(() -> userRepository.save(User.builder()
                        .nickname(userInfo.getNickname())
                        .profileImageUrl(userInfo.getProfileImageUrl())
                        .provider(provider)
                        .providerId(userInfo.getProviderId())
                        .language("ko")
                        .createdAt(LocalDateTime.now())
                        .lastLoginAt(LocalDateTime.now())
                        .build()));
    }

    @Override
    public UserResponseDTO.LoginResponse login(OAuth2UserInfo userInfo, User.Provider provider) {
        User user = saveOrUpdate(userInfo, provider);
        CustomOAuth2User loginUser = new CustomOAuth2User(user);

        String accessToken = jwtProvider.createAccessToken(loginUser);
        String refreshToken = jwtProvider.createRefreshToken(loginUser);

        refreshTokenRepository.save(user.getId(), refreshToken, REFRESH_TOKEN_TTL);

        return new UserResponseDTO.LoginResponse(accessToken, refreshToken);
    }

    @Override
    public UserResponseDTO.LoginResponse reissue(String refreshToken) {
        if (!jwtProvider.isValid(refreshToken)) {
            throw new AuthException(SecurityErrorCode.INVALID_TOKEN);
        }

        Long userId = jwtProvider.getUserId(refreshToken);

        String storedRefreshToken = refreshTokenRepository.find(userId)
                .orElseThrow(() -> new AuthException(SecurityErrorCode.REFRESH_TOKEN_NOT_FOUND));

        if (!storedRefreshToken.equals(refreshToken)) {
            throw new AuthException(SecurityErrorCode.REFRESH_TOKEN_MISMATCH);
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AuthException(SecurityErrorCode.INVALID_TOKEN));

        CustomOAuth2User loginUser = new CustomOAuth2User(user);

        String newAccessToken = jwtProvider.createAccessToken(loginUser);
        String newRefreshToken = jwtProvider.createRefreshToken(loginUser);

        refreshTokenRepository.save(userId, newRefreshToken, REFRESH_TOKEN_TTL);

        return new UserResponseDTO.LoginResponse(newAccessToken, newRefreshToken);
    }

    @Override
    public void logout(Long userId, String accessToken) {
        // Access Token 블랙리스트 등록 (남은 만료 시간만큼 유지)
        Duration remaining = jwtProvider.getRemainingExpiration(accessToken);
        if (!remaining.isZero()) {
            blacklistTokenRepository.save(accessToken, remaining);
        }
        // Refresh Token 삭제
        refreshTokenRepository.delete(userId);
    }

    @Override
    public void withdraw(Long userId, String accessToken) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserException(UserErrorCode.USER_NOT_FOUND));

        deleteAccount(user);
        logout(userId, accessToken);
    }

    @Override
    public void withdrawByProvider(User.Provider provider, String providerId) {
        User user = userRepository.findByProviderAndProviderId(provider, providerId)
                .orElseThrow(() -> new UserException(UserErrorCode.USER_NOT_FOUND));

        Long userId = user.getId();
        deleteAccount(user);
        // 앱에도 로그인돼 있었을 경우를 대비해 refreshToken을 정리한다.
        // accessToken은 이 플로우엔 없지만, 유저 row가 사라지면 findById가 바로 실패해서 어차피 막힌다.
        refreshTokenRepository.delete(userId);
    }

    private void deleteAccount(User user) {
        if (user.getProvider() == User.Provider.KAKAO) {
            socialLoginClient.unlinkKakao(user.getProviderId());
        }
        userWithdrawalCleanupService.deleteUserContent(user.getId());
        userRepository.delete(user);
    }
}
