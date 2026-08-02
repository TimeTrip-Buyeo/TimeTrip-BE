package com.example.timetrip.domain.spotAdmin.service.query;

import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminResponseDTO;

import java.util.List;

public interface AddressQueryService {

    List<SpotAdminResponseDTO.AddressSearchResponse> search(String query);

    SpotAdminResponseDTO.TourDetailResponse getDetail(String contentId);

    List<SpotAdminResponseDTO.NearbyNameCandidate> searchNearby(SpotAdminRequestDTO.TourLanguage language, double latitude, double longitude, int radius);
}
