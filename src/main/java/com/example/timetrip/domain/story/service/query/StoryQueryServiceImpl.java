package com.example.timetrip.domain.story.service.query;

import com.example.timetrip.domain.spot.exception.SpotErrorCode;
import com.example.timetrip.domain.spot.exception.SpotException;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.converter.StoryConverter;
import com.example.timetrip.domain.story.dto.StoryResponseDTO;
import com.example.timetrip.domain.story.repository.StoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoryQueryServiceImpl implements StoryQueryService {

    private final StoryRepository storyRepository;
    private final SpotRepository spotRepository;

    @Override
    public List<StoryResponseDTO.StoryResponse> getCurrentBySpotId(Long spotId) {
        if (!spotRepository.existsById(spotId)) {
            throw new SpotException(SpotErrorCode.SPOT_NOT_FOUND);
        }

        int currentMonth = LocalDate.now().getMonthValue();
        return storyRepository.findBySpotIdWithSpot(spotId).stream()
                .filter(story -> story.coversMonth(currentMonth))
                .map(StoryConverter::toStoryResponse)
                .collect(Collectors.toList());
    }
}
