package com.example.timetrip.domain.user.converter;

import com.example.timetrip.domain.user.dto.UserResponseDTO;
import com.example.timetrip.domain.user.entity.User;

public class UserConverter {

    public static UserResponseDTO.UserInfoResponse toUserInfoResponse(User user) {
        return new UserResponseDTO.UserInfoResponse(user.getId(), user.getNickname());
    }
}
