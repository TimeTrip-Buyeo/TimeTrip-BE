package com.example.timetrip.domain.user.converter;

import com.example.timetrip.domain.user.dto.UserResponseDTO;
import com.example.timetrip.domain.user.entity.User;

public class UserConverter {

    public static UserResponseDTO.UserInfoResponse toUserInfoResponse(User user) {
        return UserResponseDTO.UserInfoResponse.builder()
                .id(user.getId())
                .nickname(user.getNickname())
                .profileImageUrl(user.getProfileImageUrl())
                .language(user.getLanguage())
                .build();
    }
}
