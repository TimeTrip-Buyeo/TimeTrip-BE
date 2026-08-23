package com.example.timetrip.domain.story.converter;

import com.example.timetrip.domain.story.dto.StoryResponseDTO;
import com.example.timetrip.domain.story.entity.Story;

public class StoryConverter {

    public static StoryResponseDTO.StoryResponse toStoryResponse(Story story) {
        return new StoryResponseDTO.StoryResponse(
                story.getId(),
                story.getStoryType(),
                story.getStartMonth(),
                story.getEndMonth(),
                story.getTitleKo(),
                story.getTitleEn(),
                story.getTitleJa(),
                story.getTitleZh(),
                story.getContentKo(),
                story.getContentEn(),
                story.getContentJa(),
                story.getContentZh()
        );
    }
}
