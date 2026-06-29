package com.example.timetrip.domain.user.dto;

import lombok.Builder;
import lombok.Getter;

public class UserResponseDTO {

    @Getter
    @Builder
    public static class LoginResponse {
        private String accessToken;
        private String refreshToken;
    }

    @Getter
    @Builder
    public static class UserInfoResponse {
        private Long id;
        private String nickname;
        private String profileImageUrl;
        private String language;
    }
}
