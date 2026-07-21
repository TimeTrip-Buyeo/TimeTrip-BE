package com.example.timetrip.domain.spot.service.command;

import com.example.timetrip.domain.spot.dto.SpotRequestDTO;
import com.example.timetrip.domain.spot.dto.SpotResponseDTO;

import java.util.List;

public interface SpotCommandService {

    SpotResponseDTO.SpotResponse create(SpotRequestDTO.SpotCreateRequest request);

    SpotResponseDTO.SpotResponse registerByContentId(SpotRequestDTO.SpotRegisterRequest request);

    SpotResponseDTO.SpotResponse update(Long id, SpotRequestDTO.SpotUpdateRequest request);

    SpotResponseDTO.SpotBulkCreateResponse createBulk(List<SpotRequestDTO.SpotCreateRequest> requests);
}
