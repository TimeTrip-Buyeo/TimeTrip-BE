package com.example.timetrip.domain.user.service.command;

import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.repository.UserRepository;
import com.example.timetrip.global.oauth2.userinfo.OAuth2UserInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class UserCommandServiceImpl implements UserCommandService {

    private final UserRepository userRepository;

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
}
