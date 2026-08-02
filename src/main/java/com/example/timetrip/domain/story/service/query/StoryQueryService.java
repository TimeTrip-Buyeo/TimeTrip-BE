package com.example.timetrip.domain.story.service.query;

import com.example.timetrip.domain.story.dto.StoryResponseDTO;

import java.util.List;

public interface StoryQueryService {

    List<StoryResponseDTO.StoryResponse> getCurrentBySpotId(Long spotId);
}
