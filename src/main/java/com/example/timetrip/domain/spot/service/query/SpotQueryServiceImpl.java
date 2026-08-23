package com.example.timetrip.domain.spot.service.query;

import com.example.timetrip.domain.spot.converter.SpotConverter;
import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spot.exception.SpotErrorCode;
import com.example.timetrip.domain.spot.exception.SpotException;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
import com.example.timetrip.domain.story.repository.StoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SpotQueryServiceImpl implements SpotQueryService {

    private final SpotRepository spotRepository;
    private final StoryRepository storyRepository;
    private final AudioFileRepository audioFileRepository;

    @Override
    public List<SpotResponseDTO.SpotResponse> getAll() {
        return spotRepository.findAllByOrderByIdAsc().stream()
                .map(SpotConverter::toSpotResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SpotResponseDTO.SpotDetailResponse getById(Long id) {
        return spotRepository.findById(id)
                .map(spot -> SpotConverter.toSpotDetailResponse(spot, resolveCurrentStoryType(id)))
                .orElseThrow(() -> new SpotException(SpotErrorCode.SPOT_NOT_FOUND));
    }

    private Story.StoryType resolveCurrentStoryType(Long spotId) {
        int currentMonth = LocalDate.now().getMonthValue();
        List<Story> stories = audioFileRepository.findStoriesBySpotId(spotId);
        if (stories.isEmpty()) {
            stories = storyRepository.findBySpotIdWithSpot(spotId);
        }

        Story.StoryType currentSpecialType = stories.stream()
                .filter(story -> story.getStoryType() == Story.StoryType.SPECIAL)
                .filter(story -> coversMonth(story, currentMonth))
                .findFirst()
                .map(Story::getStoryType)
                .orElse(null);
        if (currentSpecialType != null) {
            return currentSpecialType;
        }

        return stories.stream()
                .filter(story -> story.getStoryType() == Story.StoryType.NORMAL)
                .findFirst()
                .map(Story::getStoryType)
                .orElse(null);
    }

    private boolean coversMonth(Story story, int month) {
        if (story.getStoryType() == Story.StoryType.NORMAL) {
            return true;
        }
        return story.getStartMonth() != null
                && story.getEndMonth() != null
                && story.getStartMonth() <= month
                && month <= story.getEndMonth();
    }
}
