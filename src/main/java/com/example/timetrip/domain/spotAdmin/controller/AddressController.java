package com.example.timetrip.domain.spotAdmin.controller;

import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminResponseDTO;
import com.example.timetrip.domain.spotAdmin.service.SpotAdminAccessValidator;
import com.example.timetrip.domain.spotAdmin.service.query.AddressQueryService;
import com.example.timetrip.global.apiPayload.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/spots/addresses")
@RequiredArgsConstructor
@Tag(name = "Address", description = "관광공사 Open API 장소 검색")
public class AddressController {

    private final AddressQueryService addressQueryService;
    private final SpotAdminAccessValidator spotAdminAccessValidator;

    @GetMapping("/search")
    @Operation(
            summary = "장소 검색",
            description = "키워드로 관광공사 Open API를 조회해 이름, 주소, 위도, 경도를 반환합니다. 관리자 전용 API로, X-Admin-Key 헤더가 서버에 설정된 값과 일치해야 합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<List<SpotAdminResponseDTO.AddressSearchResponse>> search(
            @RequestHeader(value = "X-Admin-Key", required = false) String adminKey,
            @RequestParam String query
    ) {
        spotAdminAccessValidator.validate(adminKey);
        return ApiResponse.onSuccess(addressQueryService.search(query));
    }

    @GetMapping("/nearby-names")
    @Operation(
            summary = "언어별 근처 명칭 후보 조회",
            description = "위경도 기준으로 언어별(EN/JP/ZH) 관광공사 Open API에서 가까운 후보(제목, 거리)를 반환합니다. "
                    + "언어별 API는 국문 API와 contentId 체계가 달라 이름으로 직접 매칭할 수 없어, 좌표로 후보를 찾은 뒤 사람이 정확한 항목을 골라야 합니다. "
                    + "관리자 전용 API로, X-Admin-Key 헤더가 서버에 설정된 값과 일치해야 합니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    public ApiResponse<List<SpotAdminResponseDTO.NearbyNameCandidate>> nearbyNames(
            @RequestHeader(value = "X-Admin-Key", required = false) String adminKey,
            @RequestParam SpotAdminRequestDTO.TourLanguage lang,
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam(defaultValue = "1000") int radius
    ) {
        spotAdminAccessValidator.validate(adminKey);
        return ApiResponse.onSuccess(addressQueryService.searchNearby(lang, latitude, longitude, radius));
    }
}
