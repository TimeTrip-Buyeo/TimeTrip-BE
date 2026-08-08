package com.example.timetrip.domain.story.service.command;

import com.example.timetrip.domain.story.dto.TimeslipRequestDTO;
import com.example.timetrip.domain.story.dto.TimeslipResponseDTO;
import com.example.timetrip.domain.user.entity.User;

public interface TimeslipCommandService {

    TimeslipResponseDTO.TimeslipPhotoSaveResponse save(User user, TimeslipRequestDTO.TimeslipPhotoSaveRequest request);
}
