package com.example.timetrip.domain.story.dto;

import com.example.timetrip.domain.story.entity.Story;

public class StoryResponseDTO {

    public record StoryResponse(
            Long id,
            Story.StoryType storyType,
            Integer startMonth,
            Integer endMonth,
            String titleKo,
            String titleEn,
            String titleJa,
            String titleZh,
            String contentKo,
            String contentEn,
            String contentJa,
            String contentZh
    ) {
    }
}
