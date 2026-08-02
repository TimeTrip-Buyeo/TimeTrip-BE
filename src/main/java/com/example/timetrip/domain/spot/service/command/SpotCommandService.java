package com.example.timetrip.domain.spot.service.command;

import com.example.timetrip.domain.spot.dto.SpotRequestDTO;
import com.example.timetrip.domain.spot.dto.SpotResponseDTO;

public interface SpotCommandService {

    SpotResponseDTO.SpotResponse create(SpotRequestDTO.SpotCreateRequest request);

    SpotResponseDTO.SpotResponse registerByContentId(SpotRequestDTO.SpotRegisterRequest request);
}
