package com.example.timetrip.domain.user.dto;

public class UserResponseDTO {

    public record LoginResponse(
            String accessToken,
            String refreshToken
    ) {
    }

    public record UserInfoResponse(
            Long id,
            String name
    ) {
    }
}
