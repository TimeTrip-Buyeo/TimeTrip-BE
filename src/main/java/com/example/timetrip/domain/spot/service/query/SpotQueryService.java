package com.example.timetrip.domain.spot.service.query;

import com.example.timetrip.domain.spot.dto.SpotResponseDTO;

import java.util.List;

public interface SpotQueryService {

    List<SpotResponseDTO.SpotResponse> getAll();

    SpotResponseDTO.SpotResponse getById(Long id);

    List<SpotResponseDTO.SpotResponse> getNearby(double latitude, double longitude);
}
