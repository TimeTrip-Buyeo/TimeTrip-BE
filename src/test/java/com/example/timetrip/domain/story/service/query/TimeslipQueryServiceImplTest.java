package com.example.timetrip.domain.story.service.query;

import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.story.dto.TimeslipResponseDTO;
import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.entity.TimeslipPhoto;
import com.example.timetrip.domain.story.exception.AudioErrorCode;
import com.example.timetrip.domain.story.exception.AudioException;
import com.example.timetrip.domain.story.exception.StoryErrorCode;
import com.example.timetrip.domain.story.exception.StoryException;
import com.example.timetrip.domain.story.exception.TimeslipErrorCode;
import com.example.timetrip.domain.story.exception.TimeslipException;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.story.repository.TimeslipPhotoRepository;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.storage.FileStorageService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TimeslipQueryServiceImplTest {

    @Mock
    private StoryRepository storyRepository;
    @Mock
    private CollectionItemRepository collectionItemRepository;
    @Mock
    private UserCollectionRepository userCollectionRepository;
    @Mock
    private AudioFileRepository audioFileRepository;
    @Mock
    private TimeslipPhotoRepository timeslipPhotoRepository;
    @Mock
    private FileStorageService fileStorageService;
    @Mock
    private OdiiAudioGuideQueryService odiiAudioGuideQueryService;

    @InjectMocks
    private TimeslipQueryServiceImpl timeslipQueryService;

    private final User user = User.builder().id(1L).language("ko").build();
    private final Spot spot = Spot.builder()
            .id(10L)
            .nameKo("부소산성")
            .location(Spot.toPoint(36.2819, 126.9121))
            .build();

    @Test
    void getTimeslipOverlay_success_returnsOverlayWithAcquiredFlag() {
        Story story = story(100L, Story.StoryType.NORMAL, null, null);
        CollectionItem item = collectionItem(200L, story);
        AudioFile audioFile = audioFile(300L, story, "ko");

        when(storyRepository.findAllBySpotIdOrderByIdAsc(10L)).thenReturn(List.of(story));
        when(collectionItemRepository.findFirstByStoryIdOrderByIdAsc(100L)).thenReturn(Optional.of(item));
        when(userCollectionRepository.findFirstByUserIdAndCollectionItemId(1L, 200L))
                .thenReturn(Optional.empty());
        when(audioFileRepository.findAllByStoryIdOrderByLanguageAsc(100L)).thenReturn(List.of(audioFile));

        TimeslipResponseDTO.TimeslipOverlayResponse response =
                timeslipQueryService.getTimeslipOverlay(user, 10L, 8, "ko");

        assertThat(response.spotId()).isEqualTo(10L);
        assertThat(response.storyId()).isEqualTo(100L);
        assertThat(response.collectionItem().collectionItemId()).isEqualTo(200L);
        assertThat(response.collectionItem().isAcquired()).isFalse();
        assertThat(response.audioGuide().audioGuideId()).isEqualTo(300L);
    }

    @Test
    void getTimeslipOverlay_throwsWhenSpotHasNoStories() {
        // 존재하지 않는 spotId도 동일하게 빈 리스트를 반환하므로 별도 분기 없이 이 케이스로 커버됨
        when(storyRepository.findAllBySpotIdOrderByIdAsc(10L)).thenReturn(List.of());

        assertThatThrownBy(() -> timeslipQueryService.getTimeslipOverlay(user, 10L, 8, "ko"))
                .isInstanceOf(TimeslipException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", TimeslipErrorCode.TIMESLIP_NOT_FOUND);
    }

    @Test
    void getTimeslipOverlay_throwsWhenNoActiveStoryForMonth() {
        Story offSeason = story(100L, Story.StoryType.SPECIAL, 12, 1);
        when(storyRepository.findAllBySpotIdOrderByIdAsc(10L)).thenReturn(List.of(offSeason));

        assertThatThrownBy(() -> timeslipQueryService.getTimeslipOverlay(user, 10L, 8, "ko"))
                .isInstanceOf(TimeslipException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", TimeslipErrorCode.TIMESLIP_NOT_FOUND);
    }

    @Test
    void getTimeslipOverlay_throwsWhenNoCollectionItemForStory() {
        Story story = story(100L, Story.StoryType.NORMAL, null, null);
        when(storyRepository.findAllBySpotIdOrderByIdAsc(10L)).thenReturn(List.of(story));
        when(collectionItemRepository.findFirstByStoryIdOrderByIdAsc(100L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> timeslipQueryService.getTimeslipOverlay(user, 10L, 8, "ko"))
                .isInstanceOf(TimeslipException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", TimeslipErrorCode.TIMESLIP_NOT_FOUND);
    }

    @Test
    void getTimeslipOverlay_prefersSpecialStoryOverNormalForSameMonth() {
        Story normal = story(100L, Story.StoryType.NORMAL, null, null);
        Story special = story(200L, Story.StoryType.SPECIAL, 7, 9);
        CollectionItem specialItem = collectionItem(300L, special);

        when(storyRepository.findAllBySpotIdOrderByIdAsc(10L)).thenReturn(List.of(normal, special));
        when(collectionItemRepository.findFirstByStoryIdOrderByIdAsc(200L)).thenReturn(Optional.of(specialItem));
        when(userCollectionRepository.findFirstByUserIdAndCollectionItemId(1L, 300L)).thenReturn(Optional.empty());
        when(audioFileRepository.findAllByStoryIdOrderByLanguageAsc(200L)).thenReturn(List.of());

        TimeslipResponseDTO.TimeslipOverlayResponse response =
                timeslipQueryService.getTimeslipOverlay(user, 10L, 8, "ko");

        assertThat(response.storyId()).isEqualTo(200L);
    }

    @Test
    void getSpotStory_throwsWhenNoActiveStory() {
        when(storyRepository.findAllBySpotIdOrderByIdAsc(10L)).thenReturn(List.of());

        assertThatThrownBy(() -> timeslipQueryService.getSpotStory(10L, 8, "ko"))
                .isInstanceOf(StoryException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", StoryErrorCode.STORY_NOT_FOUND);
    }

    @Test
    void getSpotStory_success_returnsLocationLabelAndAudioGuide() {
        Story story = story(100L, Story.StoryType.NORMAL, null, null);
        AudioFile audioFile = audioFile(300L, story, "ko");
        when(storyRepository.findAllBySpotIdOrderByIdAsc(10L)).thenReturn(List.of(story));
        when(audioFileRepository.findAllByStoryIdOrderByLanguageAsc(100L)).thenReturn(List.of(audioFile));

        TimeslipResponseDTO.SpotStoryResponse response = timeslipQueryService.getSpotStory(10L, 8, "ko");

        assertThat(response.storyId()).isEqualTo(100L);
        assertThat(response.storyType()).isEqualTo("normal");
        assertThat(response.locationLabel()).contains("부소산성");
    }

    @Test
    void getAudioGuide_throwsWhenStoryNotFound() {
        when(storyRepository.findById(100L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> timeslipQueryService.getAudioGuide(100L, "en"))
                .isInstanceOf(AudioException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", AudioErrorCode.AUDIO_NOT_FOUND);
    }

    @Test
    void getAudioGuide_throwsWhenNoAudioFiles() {
        Story story = story(100L, Story.StoryType.NORMAL, null, null);
        when(storyRepository.findById(100L)).thenReturn(Optional.of(story));
        when(audioFileRepository.findAllByStoryIdOrderByLanguageAsc(100L)).thenReturn(List.of());

        assertThatThrownBy(() -> timeslipQueryService.getAudioGuide(100L, "en"))
                .isInstanceOf(AudioException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", AudioErrorCode.AUDIO_NOT_FOUND);
    }

    @Test
    void getAudioGuide_fallsBackToKoWhenRequestedLanguageMissing() {
        Story story = story(100L, Story.StoryType.NORMAL, null, null);
        AudioFile ko = audioFile(300L, story, "ko");
        when(storyRepository.findById(100L)).thenReturn(Optional.of(story));
        when(audioFileRepository.findAllByStoryIdOrderByLanguageAsc(100L)).thenReturn(List.of(ko));

        TimeslipResponseDTO.AudioGuideResponse response = timeslipQueryService.getAudioGuide(100L, "en");

        assertThat(response.language()).isEqualTo("ko");
        assertThat(response.availableLanguages()).containsExactly("ko");
    }

    @Test
    void getNormalAudioGuideBySpotId_success_returnsOdiiAudioGuide() {
        Story normal = story(200L, Story.StoryType.NORMAL, null, null);
        when(storyRepository.findAllBySpotIdAndStoryTypeOrderByIdAsc(10L, Story.StoryType.NORMAL))
                .thenReturn(List.of(normal));
        when(audioFileRepository.findAllByStoryIdOrderByLanguageAsc(200L)).thenReturn(List.of());
        when(odiiAudioGuideQueryService.findNearbyStories(spot.getLatitude(), spot.getLongitude(), 500, 10, "zh"))
                .thenReturn(List.of(
                        odiiCandidate("먼 후보", "https://example.com/far.mp3", 200.0),
                        odiiCandidate("가까운 후보", "https://example.com/near.mp3", 20.0)
                ));

        TimeslipResponseDTO.AudioGuideResponse response =
                timeslipQueryService.getNormalAudioGuideBySpotId(10L, "zh");

        assertThat(response.storyId()).isEqualTo(200L);
        assertThat(response.audioGuideId()).isNull();
        assertThat(response.language()).isEqualTo("zh");
        assertThat(response.title()).isEqualTo("가까운 후보");
        assertThat(response.filePath()).isEqualTo("https://example.com/near.mp3");
        assertThat(response.availableLanguages()).containsExactly("ko", "en", "ja", "zh");
    }

    @Test
    void getNormalAudioGuideBySpotId_throwsWhenNormalStoryNotFound() {
        when(storyRepository.findAllBySpotIdAndStoryTypeOrderByIdAsc(10L, Story.StoryType.NORMAL))
                .thenReturn(List.of());

        assertThatThrownBy(() -> timeslipQueryService.getNormalAudioGuideBySpotId(10L, "ko"))
                .isInstanceOf(AudioException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", AudioErrorCode.AUDIO_NOT_FOUND);
    }

    @Test
    void getNormalAudioGuideBySpotId_fallsBackToKoWhenRequestedLanguageMissing() {
        Story normal = story(200L, Story.StoryType.NORMAL, null, null);
        AudioFile ko = audioFile(300L, normal, "ko");
        when(storyRepository.findAllBySpotIdAndStoryTypeOrderByIdAsc(10L, Story.StoryType.NORMAL))
                .thenReturn(List.of(normal));
        when(audioFileRepository.findAllByStoryIdOrderByLanguageAsc(200L)).thenReturn(List.of(ko));

        TimeslipResponseDTO.AudioGuideResponse response =
                timeslipQueryService.getNormalAudioGuideBySpotId(10L, "en");

        assertThat(response.language()).isEqualTo("ko");
        assertThat(response.availableLanguages()).containsExactly("ko");
        verify(odiiAudioGuideQueryService, never()).findNearbyStories(spot.getLatitude(), spot.getLongitude(), 500, 10, "en");
    }

    @Test
    void getNormalAudioGuideBySpotId_returnsDbAudioGuideWithoutCallingOdii() {
        Story normal = story(200L, Story.StoryType.NORMAL, null, null);
        AudioFile ko = audioFile(300L, normal, "ko");
        when(storyRepository.findAllBySpotIdAndStoryTypeOrderByIdAsc(10L, Story.StoryType.NORMAL))
                .thenReturn(List.of(normal));
        when(audioFileRepository.findAllByStoryIdOrderByLanguageAsc(200L)).thenReturn(List.of(ko));

        TimeslipResponseDTO.AudioGuideResponse response =
                timeslipQueryService.getNormalAudioGuideBySpotId(10L, "ko");

        assertThat(response.audioGuideId()).isEqualTo(300L);
        assertThat(response.filePath()).isEqualTo("audio300.mp3");
        verify(odiiAudioGuideQueryService, never()).findNearbyStories(spot.getLatitude(), spot.getLongitude(), 500, 10, "ko");
    }

    @Test
    void getNormalAudioGuideBySpotId_throwsWhenNeitherDbNorOdiiHasAudio() {
        Story normal = story(200L, Story.StoryType.NORMAL, null, null);
        when(storyRepository.findAllBySpotIdAndStoryTypeOrderByIdAsc(10L, Story.StoryType.NORMAL))
                .thenReturn(List.of(normal));
        when(audioFileRepository.findAllByStoryIdOrderByLanguageAsc(200L)).thenReturn(List.of());
        when(odiiAudioGuideQueryService.findNearbyStories(spot.getLatitude(), spot.getLongitude(), 500, 10, "ko"))
                .thenReturn(List.of());

        assertThatThrownBy(() -> timeslipQueryService.getNormalAudioGuideBySpotId(10L, "ko"))
                .isInstanceOf(AudioException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", AudioErrorCode.AUDIO_NOT_FOUND);
    }

    @Test
    void getFile_success_returnsResourceForOwner() {
        TimeslipPhoto photo = TimeslipPhoto.builder().id(1L).user(user).resultPhotoUrl("stored-key.png").takenAt(LocalDateTime.now()).build();
        Resource resource = new ByteArrayResource(new byte[0]);
        when(timeslipPhotoRepository.findByIdWithUser(1L)).thenReturn(Optional.of(photo));
        when(fileStorageService.loadTimeslipPhoto("stored-key.png")).thenReturn(resource);

        Resource result = timeslipQueryService.getFile(user, 1L);

        assertThat(result).isSameAs(resource);
    }

    @Test
    void getFile_throwsWhenNotOwner() {
        User owner = User.builder().id(2L).build();
        TimeslipPhoto photo = TimeslipPhoto.builder().id(1L).user(owner).resultPhotoUrl("stored-key.png").takenAt(LocalDateTime.now()).build();
        when(timeslipPhotoRepository.findByIdWithUser(1L)).thenReturn(Optional.of(photo));

        assertThatThrownBy(() -> timeslipQueryService.getFile(user, 1L))
                .isInstanceOf(TimeslipException.class)
                .hasFieldOrPropertyWithValue("baseErrorCode", TimeslipErrorCode.TIMESLIP_NOT_FOUND);
    }

    private Story story(Long id, Story.StoryType type, Integer startMonth, Integer endMonth) {
        return Story.builder()
                .id(id)
                .spot(spot)
                .storyType(type)
                .startMonth(startMonth)
                .endMonth(endMonth)
                .titleKo("스토리" + id)
                .overlayImageUrl("overlay" + id + ".png")
                .guideText("과거 건물을 현재 배경에 맞추세요")
                .build();
    }

    private CollectionItem collectionItem(Long id, Story story) {
        return CollectionItem.builder()
                .id(id)
                .story(story)
                .spot(spot)
                .nameKo("아이템" + id)
                .type(CollectionItem.ItemType.ARTIFACT)
                .isCharacter(false)
                .cardImageUrl("card" + id + ".png")
                .build();
    }

    private AudioFile audioFile(Long id, Story story, String language) {
        return AudioFile.builder()
                .id(id)
                .story(story)
                .filePath("audio" + id + ".mp3")
                .language(language)
                .durationSec(90)
                .build();
    }

    private OdiiAudioGuideQueryService.OdiiAudioGuideCandidate odiiCandidate(
            String title,
            String audioUrl,
            Double distanceMeters
    ) {
        return new OdiiAudioGuideQueryService.OdiiAudioGuideCandidate(
                "odii-" + title,
                title,
                title + " 스크립트",
                audioUrl,
                120,
                distanceMeters
        );
    }
}
