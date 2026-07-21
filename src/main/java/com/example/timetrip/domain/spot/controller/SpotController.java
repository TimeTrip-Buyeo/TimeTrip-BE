package com.example.timetrip.domain.spot.controller;

import com.example.timetrip.domain.spot.dto.SpotRequestDTO;
import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spot.service.command.SpotCommandService;
import com.example.timetrip.domain.spot.service.query.SpotQueryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/spots")
@RequiredArgsConstructor
@Tag(name = "Spot", description = "스팟 API")
public class SpotController {

    private final SpotCommandService spotCommandService;
    private final SpotQueryService spotQueryService;

    @GetMapping
    @Operation(summary = "스팟 목록 조회", description = "등록된 스팟을 id 오름차순으로 전부 반환합니다.")
    public List<SpotResponseDTO.SpotResponse> getAll() {
        return spotQueryService.getAll();
    }

    @PostMapping
    @Operation(summary = "스팟 등록", description = "요청한 검색어를 관광공사 Open API로 조회해 이름, 위도, 경도, 주소를 자동으로 채운 뒤 스팟을 등록합니다.")
    public ResponseEntity<SpotResponseDTO.SpotResponse> create(@RequestBody SpotRequestDTO.SpotCreateRequest request) {
        SpotResponseDTO.SpotResponse response = spotCommandService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/register")
    @Operation(summary = "스팟 등록(contentId 기반)", description = "장소 검색 API로 확인한 contentId를 받아 관광공사 상세 조회로 주소, 위도, 경도, 대표이미지를 채운 뒤 스팟을 등록합니다. 이름은 요청값을 그대로 사용합니다.")
    public ResponseEntity<SpotResponseDTO.SpotResponse> register(@RequestBody SpotRequestDTO.SpotRegisterRequest request) {
        SpotResponseDTO.SpotResponse response = spotCommandService.registerByContentId(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "스팟 수정", description = "id로 스팟을 조회해 요청에 담긴 필드만 부분 수정합니다. null인 필드는 변경하지 않습니다.")
    public SpotResponseDTO.SpotResponse update(@PathVariable Long id, @RequestBody SpotRequestDTO.SpotUpdateRequest request) {
        return spotCommandService.update(id, request);
    }

    @PostMapping("/bulk")
    @Operation(summary = "스팟 일괄 등록", description = "검색어 목록을 한 번에 받아 각각 검색 후 등록합니다. 개별 항목이 검색 실패해도 나머지는 계속 처리되며, 성공/실패 목록을 함께 반환합니다.")
    public ResponseEntity<SpotResponseDTO.SpotBulkCreateResponse> createBulk(@RequestBody List<SpotRequestDTO.SpotCreateRequest> requests) {
        SpotResponseDTO.SpotBulkCreateResponse response = spotCommandService.createBulk(requests);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
