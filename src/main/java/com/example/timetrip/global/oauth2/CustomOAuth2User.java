package com.example.timetrip.global.oauth2;

import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.auth.LoginUser;
import lombok.Getter;

@Getter
public class CustomOAuth2User implements LoginUser {

    private final User user;

    public CustomOAuth2User(User user) {
        this.user = user;
    }

    @Override
    public Long getId() {
        return user.getId();
    }

    // provider_providerId 형태 (ex. kakao_12345678)
    @Override
    public String getLoginId() {
        return user.getProvider().name() + "_" + user.getProviderId();
    }
}
