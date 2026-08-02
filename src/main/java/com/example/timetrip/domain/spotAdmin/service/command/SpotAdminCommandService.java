package com.example.timetrip.domain.spotAdmin.service.command;

import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;

public interface SpotAdminCommandService {

    SpotResponseDTO.SpotResponse create(SpotAdminRequestDTO.SpotCreateRequest request);

    SpotResponseDTO.SpotResponse registerByContentId(SpotAdminRequestDTO.SpotRegisterRequest request);
}
