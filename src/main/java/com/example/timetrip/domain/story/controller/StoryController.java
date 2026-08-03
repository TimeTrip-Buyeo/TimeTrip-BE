package com.example.timetrip.domain.story.controller;

import com.example.timetrip.domain.story.dto.StoryResponseDTO;
import com.example.timetrip.domain.story.service.query.StoryQueryService;
import com.example.timetrip.global.apiPayload.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/spots/{spotId}/stories")
@RequiredArgsConstructor
@Tag(name = "Story", description = "스팟 스토리(오디오 가이드) API")
public class StoryController {

    private final StoryQueryService storyQueryService;

    @GetMapping
    @Operation(summary = "스팟 스토리 조회", description = "해당 스팟에서 현재 월 기준으로 노출되는 스토리(일반 가이드/스페셜 가이드)를 반환합니다.")
    public ApiResponse<List<StoryResponseDTO.StoryResponse>> getCurrent(@PathVariable Long spotId) {
        return ApiResponse.onSuccess(storyQueryService.getCurrentBySpotId(spotId));
    }
}
