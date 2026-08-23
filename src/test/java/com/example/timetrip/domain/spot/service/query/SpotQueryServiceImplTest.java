package com.example.timetrip.domain.spot.service.query;

import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
import com.example.timetrip.domain.story.repository.StoryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SpotQueryServiceImplTest {

    @Mock
    private SpotRepository spotRepository;
    @Mock
    private StoryRepository storyRepository;
    @Mock
    private AudioFileRepository audioFileRepository;

    @InjectMocks
    private SpotQueryServiceImpl spotQueryService;

    @Test
    void getById_returnsSpecialWhenCurrentSpecialGuideExists() {
        Spot spot = spot();
        when(spotRepository.findById(1L)).thenReturn(Optional.of(spot));
        when(audioFileRepository.findStoriesBySpotId(1L))
                .thenReturn(List.of(normalStory(1L), specialStory(2L, 1, 12)));

        SpotResponseDTO.SpotDetailResponse response = spotQueryService.getById(1L);

        assertThat(response.currentStoryType()).isEqualTo(Story.StoryType.SPECIAL);
    }

    @Test
    void getById_fallsBackToNormalWhenNoCurrentSpecialGuideExists() {
        Spot spot = spot();
        int inactiveSpecialMonth = nextMonth();
        when(spotRepository.findById(1L)).thenReturn(Optional.of(spot));
        when(audioFileRepository.findStoriesBySpotId(1L))
                .thenReturn(List.of(normalStory(1L), specialStory(2L, inactiveSpecialMonth, inactiveSpecialMonth)));

        SpotResponseDTO.SpotDetailResponse response = spotQueryService.getById(1L);

        assertThat(response.currentStoryType()).isEqualTo(Story.StoryType.NORMAL);
    }

    @Test
    void getById_usesStorySpotFallbackBeforeAudioFileSpotMigration() {
        Spot spot = spot();
        when(spotRepository.findById(1L)).thenReturn(Optional.of(spot));
        when(audioFileRepository.findStoriesBySpotId(1L)).thenReturn(List.of());
        when(storyRepository.findBySpotIdWithSpot(1L))
                .thenReturn(List.of(specialStory(2L, 1, 12)));

        SpotResponseDTO.SpotDetailResponse response = spotQueryService.getById(1L);

        assertThat(response.currentStoryType()).isEqualTo(Story.StoryType.SPECIAL);
    }

    private Spot spot() {
        return Spot.builder()
                .id(1L)
                .nameKo("부소산성")
                .address("충남 부여군")
                .location(Spot.toPoint(36.281, 126.912))
                .spotType(Spot.SpotType.MAIN)
                .build();
    }

    private Story normalStory(Long id) {
        return Story.builder()
                .id(id)
                .spot(spot())
                .storyType(Story.StoryType.NORMAL)
                .titleKo("기본 가이드")
                .build();
    }

    private Story specialStory(Long id, Integer startMonth, Integer endMonth) {
        return Story.builder()
                .id(id)
                .spot(spot())
                .storyType(Story.StoryType.SPECIAL)
                .startMonth(startMonth)
                .endMonth(endMonth)
                .titleKo("스페셜 가이드")
                .build();
    }

    private int nextMonth() {
        return LocalDate.now().getMonthValue() % 12 + 1;
    }
}
