package com.example.timetrip.domain.spotAdmin.controller;

import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;
import com.example.timetrip.domain.spotAdmin.service.command.SpotAdminCommandService;
import com.example.timetrip.global.apiPayload.ApiResponse;
import com.example.timetrip.global.apiPayload.code.base.SuccessCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/spots")
@RequiredArgsConstructor
@Tag(name = "Spot Admin", description = "관광공사 Open API 연동 스팟 DB 구축 API")
public class SpotAdminController {

    private final SpotAdminCommandService spotAdminCommandService;

    @PostMapping
    @Operation(summary = "스팟 등록", description = "요청한 검색어를 관광공사 Open API로 조회해 이름, 위도, 경도, 주소를 자동으로 채운 뒤 스팟을 등록합니다.")
    public ApiResponse<SpotResponseDTO.SpotDetailResponse> create(@RequestBody SpotAdminRequestDTO.SpotCreateRequest request) {
        return ApiResponse.of(SuccessCode._CREATED, spotAdminCommandService.create(request));
    }

    @PostMapping("/register")
    @Operation(summary = "스팟 등록(contentId 기반)", description = "장소 검색 API로 확인한 contentId를 받아 관광공사 상세 조회로 주소, 위도, 경도, 대표이미지를 채운 뒤 스팟을 등록합니다. 이름은 요청값을 그대로 사용합니다.")
    public ApiResponse<SpotResponseDTO.SpotDetailResponse> register(@RequestBody SpotAdminRequestDTO.SpotRegisterRequest request) {
        return ApiResponse.of(SuccessCode._CREATED, spotAdminCommandService.registerByContentId(request));
    }
}
