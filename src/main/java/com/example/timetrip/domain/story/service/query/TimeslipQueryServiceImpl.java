package com.example.timetrip.domain.story.service.query;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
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
import com.example.timetrip.global.util.MediaUrlUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class TimeslipQueryServiceImpl implements TimeslipQueryService {

    private static final int ODII_NORMAL_RADIUS_METERS = 500;
    private static final int ODII_NORMAL_NUM_OF_ROWS = 10;

    private final StoryRepository storyRepository;
    private final CollectionItemRepository collectionItemRepository;
    private final UserCollectionRepository userCollectionRepository;
    private final AudioFileRepository audioFileRepository;
    private final TimeslipPhotoRepository timeslipPhotoRepository;
    private final FileStorageService fileStorageService;
    private final OdiiAudioGuideQueryService odiiAudioGuideQueryService;

    @Override
    public TimeslipResponseDTO.TimeslipOverlayResponse getTimeslipOverlay(
            User user, Long spotId, Integer month, String language
    ) {
        Story story = resolveActiveStory(spotId, resolveMonth(month))
                .orElseThrow(() -> new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND));

        CollectionItem collectionItem = collectionItemRepository.findFirstByStoryIdOrderByIdAsc(story.getId())
                .orElseThrow(() -> new TimeslipException(TimeslipErrorCode.TIMESLIP_NOT_FOUND));

        boolean isAcquired = userCollectionRepository
                .findFirstByUserIdAndCollectionItemId(user.getId(), collectionItem.getId())
                .isPresent();

        AudioFile audioFile = resolveAudioFile(story.getId(), language);

        return TimeslipConverter.toTimeslipOverlayResponse(story.getSpot(), story, collectionItem, isAcquired, audioFile, language);
    }

    @Override
    public TimeslipResponseDTO.SpotStoryResponse getSpotStory(Long spotId, Integer month, String language) {
        int resolvedMonth = resolveMonth(month);
        Story story = resolveActiveStory(spotId, resolvedMonth)
                .orElseThrow(() -> new StoryException(StoryErrorCode.STORY_NOT_FOUND));

        AudioFile audioFile = resolveAudioFile(story.getId(), language);

        return TimeslipConverter.toSpotStoryResponse(story.getSpot(), story, resolvedMonth, audioFile, language);
    }

    @Override
    public TimeslipResponseDTO.AudioGuideResponse getAudioGuide(Long storyId, String language) {
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new AudioException(AudioErrorCode.AUDIO_NOT_FOUND));

        return toAudioGuideResponse(story, language);
    }

    @Override
    public TimeslipResponseDTO.AudioGuideResponse getNormalAudioGuideBySpotId(Long spotId, String language) {
        Story normalStory = storyRepository
                .findAllBySpotIdAndStoryTypeOrderByIdAsc(spotId, Story.StoryType.NORMAL)
                .stream()
                .findFirst()
                .orElseThrow(() -> new AudioException(AudioErrorCode.AUDIO_NOT_FOUND));

        List<AudioFile> dbAudioFiles = audioFileRepository.findAllByStoryIdOrderByLanguageAsc(normalStory.getId());
        if (!dbAudioFiles.isEmpty()) {
            return toAudioGuideResponse(normalStory, dbAudioFiles, language);
        }

        return findOdiiNormalAudioGuide(normalStory, language)
                .orElseThrow(() -> new AudioException(AudioErrorCode.AUDIO_NOT_FOUND));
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
        List<Story> stories = storyRepository.findAllBySpotIdOrderByIdAsc(spotId);

        List<Story> activeStories = stories.stream()
                .filter(story -> story.coversMonth(month))
                .toList();

        // 같은 달에 SPECIAL과 NORMAL이 동시에 active하면 SPECIAL(계절 한정)을 우선 노출
        return activeStories.stream()
                .min(Comparator.comparing(story -> story.getStoryType() == Story.StoryType.SPECIAL ? 0 : 1));
    }

    private AudioFile resolveAudioFile(Long storyId, String language) {
        List<AudioFile> audioFiles = audioFileRepository.findAllByStoryIdOrderByLanguageAsc(storyId);
        return audioFiles.isEmpty() ? null : matchLanguage(audioFiles, language);
    }

    private TimeslipResponseDTO.AudioGuideResponse toAudioGuideResponse(Story story, String language) {
        List<AudioFile> audioFiles = audioFileRepository.findAllByStoryIdOrderByLanguageAsc(story.getId());
        if (audioFiles.isEmpty()) {
            throw new AudioException(AudioErrorCode.AUDIO_NOT_FOUND);
        }

        return toAudioGuideResponse(story, audioFiles, language);
    }

    private TimeslipResponseDTO.AudioGuideResponse toAudioGuideResponse(
            Story story,
            List<AudioFile> audioFiles,
            String language
    ) {
        AudioFile matched = matchLanguage(audioFiles, language);
        List<String> availableLanguages = audioFiles.stream().map(AudioFile::getLanguage).toList();

        return TimeslipConverter.toAudioGuideResponse(matched, story, availableLanguages, language);
    }

    private Optional<TimeslipResponseDTO.AudioGuideResponse> findOdiiNormalAudioGuide(Story normalStory, String language) {
        if (normalStory.getSpot() == null || normalStory.getSpot().getLocation() == null) {
            return Optional.empty();
        }

        String normalizedLanguage = CollectionResponseDTO.normalizeLanguage(language);
        try {
            return odiiAudioGuideQueryService.findNearbyStories(
                            normalStory.getSpot().getLatitude(),
                            normalStory.getSpot().getLongitude(),
                            ODII_NORMAL_RADIUS_METERS,
                            ODII_NORMAL_NUM_OF_ROWS,
                            normalizedLanguage
                    )
                    .stream()
                    .filter(candidate -> candidate.audioUrl() != null && !candidate.audioUrl().isBlank())
                    .min(Comparator.comparing(
                            OdiiAudioGuideQueryService.OdiiAudioGuideCandidate::distanceMeters,
                            Comparator.nullsLast(Double::compareTo)
                    ))
                    .map(candidate -> toOdiiAudioGuideResponse(normalStory, candidate, normalizedLanguage));
        } catch (RuntimeException exception) {
            log.warn("Odii normal audio guide lookup failed. spotId={}, storyId={}, language={}",
                    normalStory.getSpot().getId(), normalStory.getId(), normalizedLanguage, exception);
            return Optional.empty();
        }
    }

    private TimeslipResponseDTO.AudioGuideResponse toOdiiAudioGuideResponse(
            Story story,
            OdiiAudioGuideQueryService.OdiiAudioGuideCandidate candidate,
            String language
    ) {
        String title = candidate.title() == null || candidate.title().isBlank()
                ? CollectionResponseDTO.resolveStoryTitle(story, language)
                : candidate.title();

        return new TimeslipResponseDTO.AudioGuideResponse(
                null,
                story.getId(),
                title,
                language,
                MediaUrlUtils.encodeHttpUrl(candidate.audioUrl()),
                candidate.durationSec(),
                candidate.script(),
                List.of("ko", "en", "ja", "zh")
        );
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
