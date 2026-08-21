package com.example.timetrip.domain.story.service.query;

import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.story.converter.TimeslipConverter;
import com.example.timetrip.domain.story.dto.TimeslipResponseDTO;
import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.exception.AudioErrorCode;
import com.example.timetrip.domain.story.exception.AudioException;
import com.example.timetrip.domain.story.exception.StoryErrorCode;
import com.example.timetrip.domain.story.exception.StoryException;
import com.example.timetrip.domain.story.exception.TimeslipErrorCode;
import com.example.timetrip.domain.story.exception.TimeslipException;
import com.example.timetrip.domain.story.entity.TimeslipPhoto;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.story.repository.TimeslipPhotoRepository;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.global.storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TimeslipQueryServiceImpl implements TimeslipQueryService {

    private final StoryRepository storyRepository;
    private final CollectionItemRepository collectionItemRepository;
    private final UserCollectionRepository userCollectionRepository;
    private final AudioFileRepository audioFileRepository;
    private final TimeslipPhotoRepository timeslipPhotoRepository;
    private final FileStorageService fileStorageService;

    @Override
    public TimeslipResponseDTO.TimeslipOverlayResponse getTimeslipOverlay(
            User user, Long spotId, Integer month, String language
    ) {
        Story story = resolveActiveStory(spotId, resolveMonth(month))
                .orElseThrow(() -> new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND));

        CollectionItem collectionItem = collectionItemRepository.findFirstByStoryIdAndSpotIdOrderByIdAsc(story.getId(), spotId)
                .or(() -> collectionItemRepository.findFirstByStoryIdOrderByIdAsc(story.getId()))
                .orElseThrow(() -> new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND));

        boolean isAcquired = userCollectionRepository
                .findFirstByUserIdAndCollectionItemId(user.getId(), collectionItem.getId())
                .isPresent();

        AudioFile audioFile = resolveAudioFile(story.getId(), spotId, language);
        Spot spot = resolveSpot(story, audioFile);

        return TimeslipConverter.toTimeslipOverlayResponse(spot, story, collectionItem, isAcquired, audioFile, language);
    }

    @Override
    public TimeslipResponseDTO.SpotStoryResponse getSpotStory(Long spotId, Integer month, String language) {
        int resolvedMonth = resolveMonth(month);
        Story story = resolveActiveStory(spotId, resolvedMonth)
                .orElseThrow(() -> new StoryException(StoryErrorCode.STORY_NOT_FOUND));

        AudioFile audioFile = resolveAudioFile(story.getId(), spotId, language);
        Spot spot = resolveSpot(story, audioFile);

        return TimeslipConverter.toSpotStoryResponse(spot, story, resolvedMonth, audioFile, language);
    }

    @Override
    public TimeslipResponseDTO.AudioGuideResponse getAudioGuide(Long storyId, Long spotId, String language) {
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new AudioException(AudioErrorCode.AUDIO_NOT_FOUND));

        List<AudioFile> audioFiles = findAudioFiles(storyId, spotId);
        if (audioFiles.isEmpty()) {
            throw new AudioException(AudioErrorCode.AUDIO_NOT_FOUND);
        }

        AudioFile matched = matchLanguage(audioFiles, language);
        List<String> availableLanguages = audioFiles.stream().map(AudioFile::getLanguage).toList();

        return TimeslipConverter.toAudioGuideResponse(matched, story, availableLanguages, language);
    }

    @Override
    public Resource getFile(User user, Long timeslipPhotoId) {
        TimeslipPhoto timeslipPhoto = timeslipPhotoRepository.findByIdWithUser(timeslipPhotoId)
                .orElseThrow(() -> new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND));

        if (!timeslipPhoto.getUser().getId().equals(user.getId())) {
            throw new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND);
        }

        return fileStorageService.loadTimeslipPhoto(timeslipPhoto.getResultPhotoUrl());
    }

    private Optional<Story> resolveActiveStory(Long spotId, int month) {
        List<Story> stories = audioFileRepository.findStoriesBySpotId(spotId);
        if (stories == null) {
            stories = List.of();
        }
        if (stories.isEmpty()) {
            stories = storyRepository.findAllBySpotIdOrderByIdAsc(spotId);
        }

        List<Story> activeStories = stories.stream()
                .filter(story -> story.coversMonth(month))
                .toList();

        // 같은 달에 SPECIAL과 NORMAL이 동시에 active하면 SPECIAL(계절 한정)을 우선 노출
        return activeStories.stream()
                .min(Comparator.comparing(story -> story.getStoryType() == Story.StoryType.SPECIAL ? 0 : 1));
    }

    private AudioFile resolveAudioFile(Long storyId, Long spotId, String language) {
        List<AudioFile> audioFiles = findAudioFiles(storyId, spotId);
        return audioFiles.isEmpty() ? null : matchLanguage(audioFiles, language);
    }

    private List<AudioFile> findAudioFiles(Long storyId, Long spotId) {
        if (spotId == null) {
            return audioFileRepository.findAllByStoryIdOrderByLanguageAsc(storyId);
        }
        List<AudioFile> audioFiles = audioFileRepository.findAllByStoryIdAndOptionalSpotIdOrderByLanguageAsc(storyId, spotId);
        if (audioFiles == null) {
            audioFiles = List.of();
        }
        if (audioFiles.isEmpty()) {
            return audioFileRepository.findAllByStoryIdOrderByLanguageAsc(storyId);
        }
        return audioFiles;
    }

    private Spot resolveSpot(Story story, AudioFile audioFile) {
        if (audioFile != null && audioFile.getSpot() != null) {
            return audioFile.getSpot();
        }
        return story.getSpot();
    }

    private AudioFile matchLanguage(List<AudioFile> audioFiles, String language) {
        String normalized = language == null || language.isBlank() ? "ko" : language.toLowerCase();
        return audioFiles.stream()
                .filter(audioFile -> audioFile.getLanguage().equalsIgnoreCase(normalized))
                .findFirst()
                .or(() -> audioFiles.stream().filter(audioFile -> "ko".equalsIgnoreCase(audioFile.getLanguage())).findFirst())
                .orElse(audioFiles.get(0));
    }

    private int resolveMonth(Integer month) {
        return month != null ? month : LocalDate.now().getMonthValue();
    }
}
