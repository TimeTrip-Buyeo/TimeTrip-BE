package com.example.timetrip.domain.user.service.command;

import com.example.timetrip.domain.user.dto.UserResponseDTO;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.repository.UserRepository;
import com.example.timetrip.global.exception.AuthException;
import com.example.timetrip.global.exception.SecurityErrorCode;
import com.example.timetrip.global.jwt.BlacklistTokenRepository;
import com.example.timetrip.global.jwt.JwtProvider;
import com.example.timetrip.global.jwt.RefreshTokenRepository;
import com.example.timetrip.global.oauth2.CustomOAuth2User;
import com.example.timetrip.global.oauth2.userinfo.OAuth2UserInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Collections;

@Service
@RequiredArgsConstructor
@Transactional
public class UserCommandServiceImpl implements UserCommandService {

    private static final Duration REFRESH_TOKEN_TTL = Duration.ofDays(7);

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;
    private final RefreshTokenRepository refreshTokenRepository;
    private final BlacklistTokenRepository blacklistTokenRepository;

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
    public UserResponseDTO.LoginResponse reissue(String accessToken, String refreshToken) {
        // Access Token 블랙리스트 확인 (로그아웃된 경우)
        if (blacklistTokenRepository.isBlacklisted(accessToken)) {
            throw new AuthException(SecurityErrorCode.BLACKLISTED_TOKEN);
        }

        // Refresh Token 서명/만료 검증
        if (!jwtProvider.isValid(refreshToken)) {
            throw new AuthException(SecurityErrorCode.INVALID_TOKEN);
        }

        Long userId = jwtProvider.getUserId(refreshToken);

        // Redis에 저장된 Refresh Token 조회
        String savedToken = refreshTokenRepository.find(userId)
                .orElseThrow(() -> new AuthException(SecurityErrorCode.REFRESH_TOKEN_NOT_FOUND));

        // 요청 토큰 vs 저장 토큰 비교
        if (!savedToken.equals(refreshToken)) {
            throw new AuthException(SecurityErrorCode.REFRESH_TOKEN_MISMATCH);
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AuthException(SecurityErrorCode.INVALID_TOKEN));

        CustomOAuth2User loginUser = new CustomOAuth2User(user, Collections.emptyMap());

        String newAccessToken = jwtProvider.createAccessToken(loginUser);
        String newRefreshToken = jwtProvider.createRefreshToken(loginUser);

        // Refresh Token Rotation
        refreshTokenRepository.save(userId, newRefreshToken, REFRESH_TOKEN_TTL);

        return UserResponseDTO.LoginResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken)
                .build();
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
}
