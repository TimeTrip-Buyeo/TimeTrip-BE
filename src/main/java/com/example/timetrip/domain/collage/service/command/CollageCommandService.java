package com.example.timetrip.domain.collage.service.command;

import com.example.timetrip.domain.collage.dto.CollageRequestDTO;
import com.example.timetrip.domain.collage.dto.CollageResponseDTO;
import com.example.timetrip.domain.user.entity.User;

public interface CollageCommandService {

    CollageResponseDTO.CollageCreateResponse create(User user, CollageRequestDTO.CollageCreateRequest request);

    CollageResponseDTO.FrameResponse createFrame(String adminKey, CollageRequestDTO.FrameCreateRequest request);
}
