package com.example.timetrip.domain.spotAdmin.controller;

import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminResponseDTO;
import com.example.timetrip.domain.spotAdmin.service.SpotAdminAccessValidator;
import com.example.timetrip.domain.spotAdmin.service.command.SpotAdminCommandService;
import com.example.timetrip.global.apiPayload.ApiResponse;
import com.example.timetrip.global.apiPayload.code.base.SuccessCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/spots")
@RequiredArgsConstructor
@Tag(name = "Spot Admin", description = "관광공사 Open API 연동 스팟 DB 구축 API")
public class SpotAdminController {

    private final SpotAdminCommandService spotAdminCommandService;
    private final SpotAdminAccessValidator spotAdminAccessValidator;

    @PostMapping
    @Operation(
            summary = "스팟 등록",
            description = "요청한 검색어를 관광공사 Open API로 조회해 이름, 위도, 경도, 주소를 자동으로 채운 뒤 스팟을 등록합니다. 관리자 전용 API로, X-Admin-Key 헤더가 서버에 설정된 값과 일치해야 합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<SpotResponseDTO.SpotDetailResponse> create(
            @RequestHeader(value = "X-Admin-Key", required = false) String adminKey,
            @RequestBody SpotAdminRequestDTO.SpotCreateRequest request
    ) {
        spotAdminAccessValidator.validate(adminKey);
        return ApiResponse.of(SuccessCode._CREATED, spotAdminCommandService.create(request));
    }

    @PostMapping("/register")
    @Operation(
            summary = "스팟 등록(contentId 기반)",
            description = "장소 검색 API로 확인한 contentId를 받아 관광공사 상세 조회로 주소, 위도, 경도, 대표이미지를 채운 뒤 스팟을 등록합니다. 이름은 요청값을 그대로 사용합니다. 관리자 전용 API로, X-Admin-Key 헤더가 서버에 설정된 값과 일치해야 합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<SpotResponseDTO.SpotDetailResponse> register(
            @RequestHeader(value = "X-Admin-Key", required = false) String adminKey,
            @RequestBody SpotAdminRequestDTO.SpotRegisterRequest request
    ) {
        spotAdminAccessValidator.validate(adminKey);
        return ApiResponse.of(SuccessCode._CREATED, spotAdminCommandService.registerByContentId(request));
    }

    @PostMapping("/stories/normal/sync")
    @Operation(
            summary = "NORMAL 스토리 동기화",
            description = "NORMAL 스토리 스크립트가 없는 스팟을 관광공사 Odii 오디오가이드 API로 보강합니다. 관리자 전용 API로, X-Admin-Key 헤더가 서버에 설정된 값과 일치해야 합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<SpotAdminResponseDTO.NormalStorySyncResponse> syncNormalStories(
            @RequestHeader(value = "X-Admin-Key", required = false) String adminKey,
            @RequestBody(required = false) SpotAdminRequestDTO.NormalStorySyncRequest request
    ) {
        spotAdminAccessValidator.validate(adminKey);
        return ApiResponse.of(SuccessCode.NORMAL_STORY_SYNC_OK, spotAdminCommandService.syncNormalStories(request));
    }
}
