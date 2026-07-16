package com.example.timetrip.global.oauth2.userinfo;

public interface OAuth2UserInfo {

    String getProviderId();

    String getNickname();

    String getProfileImageUrl();
}
