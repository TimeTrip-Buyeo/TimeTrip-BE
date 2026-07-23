package com.example.timetrip.domain.user.dto;

public class UserRequestDTO {

    public record ReissueRequest(
            String accessToken,
            String refreshToken
    ) {
    }
}
