package com.example.timetrip.domain.spot.service.query;

import com.example.timetrip.domain.spot.dto.SpotRequestDTO;
import com.example.timetrip.domain.spot.dto.SpotResponseDTO;

import java.util.List;

public interface AddressQueryService {

    List<SpotResponseDTO.AddressSearchResponse> search(String query);

    SpotResponseDTO.TourDetailResponse getDetail(String contentId);

    List<SpotResponseDTO.NearbyNameCandidate> searchNearby(SpotRequestDTO.TourLanguage language, double latitude, double longitude, int radius);
}
