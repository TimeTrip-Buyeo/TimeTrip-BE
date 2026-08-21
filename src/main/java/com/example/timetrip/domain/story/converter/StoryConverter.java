package com.example.timetrip.domain.story.converter;

import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.dto.StoryResponseDTO;
import com.example.timetrip.domain.story.entity.Story;

import java.util.List;

public class StoryConverter {

    public static StoryResponseDTO.StoryResponse toStoryResponse(Story story) {
        return toStoryResponse(story, List.of());
    }

    public static StoryResponseDTO.StoryResponse toStoryResponse(Story story, List<AudioFile> audioFiles) {
        return new StoryResponseDTO.StoryResponse(
                story.getId(),
                story.getStoryType(),
                story.getStartMonth(),
                story.getEndMonth(),
                story.getTitleKo(),
                story.getTitleEn(),
                story.getTitleJa(),
                story.getTitleZh(),
                resolveContent(story.getContentKo(), audioFiles, "ko"),
                resolveContent(story.getContentEn(), audioFiles, "en"),
                resolveContent(story.getContentJa(), audioFiles, "ja"),
                resolveContent(story.getContentZh(), audioFiles, "zh")
        );
    }

    private static String resolveContent(String storyContent, List<AudioFile> audioFiles, String language) {
        if (storyContent != null && !storyContent.isBlank()) {
            return storyContent;
        }
        return audioFiles.stream()
                .filter(audioFile -> language.equalsIgnoreCase(audioFile.getLanguage()))
                .map(AudioFile::getScript)
                .filter(script -> script != null && !script.isBlank())
                .findFirst()
                .orElse(null);
    }
}
