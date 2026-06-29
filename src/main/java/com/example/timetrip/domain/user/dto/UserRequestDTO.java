package com.example.timetrip.domain.user.dto;

import lombok.Getter;

public class UserRequestDTO {

    @Getter
    public static class ReissueRequest {
        private String accessToken;
        private String refreshToken;
    }
}
