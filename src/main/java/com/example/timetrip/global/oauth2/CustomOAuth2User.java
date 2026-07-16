package com.example.timetrip.global.oauth2;

import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.auth.LoginUser;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

@Getter
public class CustomOAuth2User implements OAuth2User, LoginUser {

    private final User user;
    private final Map<String, Object> attributes;

    public CustomOAuth2User(User user, Map<String, Object> attributes) {
        this.user = user;
        this.attributes = attributes;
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

    @Override
    public String getName() {
        return user.getNickname();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }
}
