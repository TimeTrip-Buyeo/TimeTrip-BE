package com.example.timetrip.domain.spotAdmin.service.command;

import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminResponseDTO;

public interface SpotAdminCommandService {

    SpotResponseDTO.SpotDetailResponse create(SpotAdminRequestDTO.SpotCreateRequest request);

    SpotResponseDTO.SpotDetailResponse registerByContentId(SpotAdminRequestDTO.SpotRegisterRequest request);

    SpotAdminResponseDTO.NormalStorySyncResponse syncNormalStories(
            SpotAdminRequestDTO.NormalStorySyncRequest request
    );
}
