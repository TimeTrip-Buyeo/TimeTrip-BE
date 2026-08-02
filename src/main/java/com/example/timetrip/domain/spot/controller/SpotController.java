package com.example.timetrip.domain.spot.controller;

import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spot.service.query.SpotQueryService;
import com.example.timetrip.global.apiPayload.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/spots")
@RequiredArgsConstructor
@Tag(name = "Spot", description = "스팟 API")
public class SpotController {

    private final SpotQueryService spotQueryService;

    @GetMapping
    @Operation(summary = "스팟 목록 조회", description = "등록된 스팟을 id 오름차순으로 전부 반환합니다.")
    public ApiResponse<List<SpotResponseDTO.SpotResponse>> getAll() {
        return ApiResponse.onSuccess(spotQueryService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "스팟 상세 조회", description = "id로 스팟 상세 정보를 조회합니다.")
    public ApiResponse<SpotResponseDTO.SpotResponse> getById(@PathVariable Long id) {
        return ApiResponse.onSuccess(spotQueryService.getById(id));
    }

    @GetMapping("/nearby")
    @Operation(summary = "내 주변 스팟 조회", description = "위경도 기준 반경 2km 이내의 스팟을 가까운 순으로 반환합니다.")
    public ApiResponse<List<SpotResponseDTO.SpotResponse>> getNearby(
            @RequestParam Double latitude,
            @RequestParam Double longitude
    ) {
        return ApiResponse.onSuccess(spotQueryService.getNearby(latitude, longitude));
    }
}
