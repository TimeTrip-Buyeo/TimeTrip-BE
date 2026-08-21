package com.example.timetrip.domain.story.service.query;

import com.example.timetrip.domain.spot.exception.SpotErrorCode;
import com.example.timetrip.domain.spot.exception.SpotException;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.converter.StoryConverter;
import com.example.timetrip.domain.story.dto.StoryResponseDTO;
import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
import com.example.timetrip.domain.story.repository.StoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoryQueryServiceImpl implements StoryQueryService {

    private final StoryRepository storyRepository;
    private final SpotRepository spotRepository;
    private final AudioFileRepository audioFileRepository;

    @Override
    public List<StoryResponseDTO.StoryResponse> getCurrentBySpotId(Long spotId) {
        if (!spotRepository.existsById(spotId)) {
            throw new SpotException(SpotErrorCode.SPOT_NOT_FOUND);
        }

        int currentMonth = LocalDate.now().getMonthValue();
        List<Story> stories = audioFileRepository.findStoriesBySpotId(spotId);
        if (stories.isEmpty()) {
            stories = storyRepository.findBySpotIdWithSpot(spotId);
        }

        Map<Long, List<AudioFile>> audioFilesByStoryId = stories.stream()
                .collect(Collectors.toMap(
                        Story::getId,
                        story -> audioFileRepository.findAllByStoryIdAndOptionalSpotIdOrderByLanguageAsc(story.getId(), spotId)
                ));

        return stories.stream()
                .filter(story -> story.coversMonth(currentMonth))
                .map(story -> StoryConverter.toStoryResponse(
                        story,
                        audioFilesByStoryId.getOrDefault(story.getId(), List.of())
                ))
                .collect(Collectors.toList());
    }
}
