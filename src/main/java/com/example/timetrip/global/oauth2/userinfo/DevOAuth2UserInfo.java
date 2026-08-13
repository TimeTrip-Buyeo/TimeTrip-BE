package com.example.timetrip.global.oauth2.userinfo;

// 개발 환경 전용 더미 사용자 정보. 실제 provider 호출 없이 email을 providerId로 사용한다.
public class DevOAuth2UserInfo implements OAuth2UserInfo {

    private final String email;

    public DevOAuth2UserInfo(String email) {
        this.email = email;
    }

    @Override
    public String getProviderId() {
        return email;
    }

    @Override
    public String getNickname() {
        return email;
    }

    @Override
    public String getProfileImageUrl() {
        return null;
    }
}
