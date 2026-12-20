package com.example.timetrip.domain.collage.service.command;

import com.example.timetrip.domain.collage.dto.SelfiePhotoRequestDTO;
import com.example.timetrip.domain.collage.dto.SelfiePhotoResponseDTO;
import com.example.timetrip.domain.user.entity.User;

public interface SelfiePhotoCommandService {

    SelfiePhotoResponseDTO.SelfiePhotoSaveResponse save(User user, SelfiePhotoRequestDTO.SelfiePhotoSaveRequest request);

    void delete(User user, Long selfiePhotoId);
}
