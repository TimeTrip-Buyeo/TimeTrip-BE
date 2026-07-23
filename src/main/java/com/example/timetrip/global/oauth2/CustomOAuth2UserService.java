package com.example.timetrip.global.oauth2;

import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.service.command.UserCommandService;
import com.example.timetrip.global.oauth2.userinfo.GoogleOAuth2UserInfo;
import com.example.timetrip.global.oauth2.userinfo.KakaoOAuth2UserInfo;
import com.example.timetrip.global.oauth2.userinfo.OAuth2UserInfo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserCommandService userCommandService;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        Map<String, Object> attributes = oAuth2User.getAttributes();

        log.info("OAuth2 로그인 시도 - provider: {}", registrationId);
        log.info("OAuth2 attributes: {}", attributes);

        OAuth2UserInfo userInfo = resolveUserInfo(registrationId, attributes);
        User.Provider provider = User.Provider.valueOf(registrationId.toUpperCase());

        User user = userCommandService.saveOrUpdate(userInfo, provider);

        log.info("OAuth2 로그인 성공 - userId: {}, nickname: {}", user.getId(), user.getNickname());

        return new CustomOAuth2User(user, attributes);
    }

    private OAuth2UserInfo resolveUserInfo(String registrationId, Map<String, Object> attributes) {
        return switch (registrationId) {
            case "kakao" -> new KakaoOAuth2UserInfo(attributes);
            case "google" -> new GoogleOAuth2UserInfo(attributes);
            default -> throw new OAuth2AuthenticationException("지원하지 않는 소셜 로그인입니다: " + registrationId);
        };
    }
}
