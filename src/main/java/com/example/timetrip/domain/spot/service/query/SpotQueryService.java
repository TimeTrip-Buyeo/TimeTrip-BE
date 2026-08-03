package com.example.timetrip.domain.spot.service.query;

import com.example.timetrip.domain.spot.dto.SpotResponseDTO;

import java.util.List;

public interface SpotQueryService {

    List<SpotResponseDTO.SpotResponse> getAll();

    SpotResponseDTO.SpotDetailResponse getById(Long id);
}
