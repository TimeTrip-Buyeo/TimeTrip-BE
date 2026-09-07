package com.example.timetrip.domain.story.service.query;

import com.example.timetrip.domain.collection.entity.CollectionItem;
import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.collection.repository.CollectionItemRepository;
import com.example.timetrip.domain.collection.repository.UserCollectionRepository;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.repository.SpotRepository;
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
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static com.example.timetrip.global.util.MediaUrlUtils.encodeHttpUrl;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TimeslipQueryServiceImpl implements TimeslipQueryService {

    private static final int NORMAL_AUDIO_GUIDE_SEARCH_RADIUS_METERS = 500;
    private static final int NORMAL_AUDIO_GUIDE_SEARCH_SIZE = 10;
    private static final int NORMAL_AUDIO_GUIDE_KEYWORD_SEARCH_SIZE = 20;
    private static final double EARTH_RADIUS_METERS = 6_371_000;
    private static final Set<String> DB_FALLBACK_NORMAL_AUDIO_SPOT_NAMES = Set.of(
            "무량사(부여)",
            "국립부여박물관",
            "서동요테마파크",
            "백제문화단지",
            "천정대"
    );

    private final SpotRepository spotRepository;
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
        Spot spot = spotRepository.findById(spotId)
                .orElseThrow(() -> new AudioException(AudioErrorCode.AUDIO_NOT_FOUND));

        String normalizedLanguage = normalizeLanguage(language);
        boolean openApiSupported = supportsOpenApiNormalAudioGuide(spot);

        if (openApiSupported) {
            Optional<OpenApiAudioGuide> requestedOpenApiGuide =
                    findOpenApiNormalAudioGuide(spot, normalizedLanguage);
            if (requestedOpenApiGuide.isPresent()) {
                return toOpenApiAudioGuideResponse(spot, requestedOpenApiGuide.get());
            }
        }

        Optional<TimeslipResponseDTO.AudioGuideResponse> requestedDbGuide =
                findDbNormalAudioGuideBySpotId(spotId, normalizedLanguage);
        if (requestedDbGuide.isPresent()) {
            return requestedDbGuide.get();
        }

        if (openApiSupported && !"ko".equals(normalizedLanguage)) {
            Optional<OpenApiAudioGuide> koreanOpenApiGuide = findOpenApiNormalAudioGuide(spot, "ko");
            if (koreanOpenApiGuide.isPresent()) {
                return toOpenApiAudioGuideResponse(spot, koreanOpenApiGuide.get());
            }
        }

        return findDbNormalAudioGuideBySpotId(spotId, "ko")
                .orElseThrow(() -> new AudioException(AudioErrorCode.AUDIO_NOT_FOUND));
    }

    private Optional<TimeslipResponseDTO.AudioGuideResponse> findDbNormalAudioGuideBySpotId(
            Long spotId,
            String language
    ) {
        Story normalStory = storyRepository
                .findAllBySpotIdAndStoryTypeOrderByIdAsc(spotId, Story.StoryType.NORMAL)
                .stream()
                .findFirst()
                .orElse(null);

        if (normalStory == null) {
            return Optional.empty();
        }

        return audioFileRepository.findFirstByStoryIdAndLanguageIgnoreCase(normalStory.getId(), language)
                .map(audioFile -> TimeslipConverter.toAudioGuideResponse(
                        audioFile,
                        normalStory,
                        findAvailableLanguages(normalStory.getId()),
                        language
                ));
    }

    private List<String> findAvailableLanguages(Long storyId) {
        return audioFileRepository.findAllByStoryIdOrderByLanguageAsc(storyId)
                .stream()
                .map(AudioFile::getLanguage)
                .toList();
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

        AudioFile matched = matchLanguage(audioFiles, language);
        List<String> availableLanguages = audioFiles.stream().map(AudioFile::getLanguage).toList();

        return TimeslipConverter.toAudioGuideResponse(matched, story, availableLanguages, language);
    }

    private Optional<OpenApiAudioGuide> findOpenApiNormalAudioGuide(Spot spot, String language) {
        OpenApiLookupResult locationResult = findOpenApiNormalAudioGuideByLocation(spot, language);
        if (locationResult.guide().isPresent() || locationResult.failed()) {
            return locationResult.guide();
        }
        return findOpenApiNormalAudioGuideByKeyword(spot, language);
    }

    private OpenApiLookupResult findOpenApiNormalAudioGuideByLocation(Spot spot, String language) {
        try {
            List<OdiiAudioGuideQueryService.OdiiAudioGuideCandidate> candidates =
                    odiiAudioGuideQueryService.findNearbyStories(
                            spot.getLatitude(),
                            spot.getLongitude(),
                            NORMAL_AUDIO_GUIDE_SEARCH_RADIUS_METERS,
                            NORMAL_AUDIO_GUIDE_SEARCH_SIZE,
                            language
                    );

            return new OpenApiLookupResult(selectNearestPlayableCandidate(spot, candidates, language), false);
        } catch (RuntimeException exception) {
            log.warn("Odii location audio guide lookup failed. spotId={}, language={}", spot.getId(), language, exception);
            return new OpenApiLookupResult(Optional.empty(), true);
        }
    }

    private Optional<OpenApiAudioGuide> findOpenApiNormalAudioGuideByKeyword(Spot spot, String language) {
        try {
            List<OdiiAudioGuideQueryService.OdiiAudioGuideCandidate> candidates =
                    odiiAudioGuideQueryService.findKeywordStories(
                            spot.getNameKo(),
                            NORMAL_AUDIO_GUIDE_KEYWORD_SEARCH_SIZE,
                            language
                    );

            return selectNearestPlayableCandidate(spot, candidates, language);
        } catch (RuntimeException exception) {
            log.warn("Odii keyword audio guide lookup failed. spotId={}, language={}", spot.getId(), language, exception);
            return Optional.empty();
        }
    }

    private Optional<OpenApiAudioGuide> selectNearestPlayableCandidate(
            Spot spot,
            List<OdiiAudioGuideQueryService.OdiiAudioGuideCandidate> candidates,
            String language
    ) {
        if (candidates == null || candidates.isEmpty()) {
            return Optional.empty();
        }

        return candidates.stream()
                .filter(candidate -> hasText(candidate.audioUrl()))
                .min(Comparator.comparing(
                        candidate -> resolveDistanceMeters(spot, candidate),
                        Comparator.nullsLast(Double::compareTo)
                ))
                .map(candidate -> new OpenApiAudioGuide(candidate, language));
    }

    private Double resolveDistanceMeters(Spot spot, OdiiAudioGuideQueryService.OdiiAudioGuideCandidate candidate) {
        if (candidate.distanceMeters() != null) {
            return candidate.distanceMeters();
        }
        if (candidate.latitude() == null || candidate.longitude() == null) {
            return null;
        }
        return calculateDistanceMeters(
                spot.getLatitude(),
                spot.getLongitude(),
                candidate.latitude(),
                candidate.longitude()
        );
    }

    private double calculateDistanceMeters(double fromLatitude, double fromLongitude, double toLatitude, double toLongitude) {
        double fromLatRad = Math.toRadians(fromLatitude);
        double toLatRad = Math.toRadians(toLatitude);
        double deltaLatRad = Math.toRadians(toLatitude - fromLatitude);
        double deltaLonRad = Math.toRadians(toLongitude - fromLongitude);

        double haversine = Math.sin(deltaLatRad / 2) * Math.sin(deltaLatRad / 2)
                + Math.cos(fromLatRad) * Math.cos(toLatRad)
                * Math.sin(deltaLonRad / 2) * Math.sin(deltaLonRad / 2);
        return EARTH_RADIUS_METERS * 2 * Math.atan2(Math.sqrt(haversine), Math.sqrt(1 - haversine));
    }

    private TimeslipResponseDTO.AudioGuideResponse toOpenApiAudioGuideResponse(
            Spot spot,
            OpenApiAudioGuide openApiAudioGuide
    ) {
        OdiiAudioGuideQueryService.OdiiAudioGuideCandidate candidate = openApiAudioGuide.candidate();
        String language = openApiAudioGuide.language();

        return new TimeslipResponseDTO.AudioGuideResponse(
                null,
                null,
                candidate.externalStoryId(),
                "odii",
                resolveOpenApiTitle(candidate.title(), spot, language),
                language,
                encodeHttpUrl(candidate.audioUrl()),
                candidate.durationSec(),
                candidate.script(),
                List.of(language)
        );
    }

    private String resolveOpenApiTitle(String title, Spot spot, String language) {
        if (hasText(title)) {
            return title;
        }
        return CollectionResponseDTO.resolveSpotName(spot, language) + " 일반 가이드";
    }

    private AudioFile matchLanguage(List<AudioFile> audioFiles, String language) {
        String normalized = normalizeLanguage(language);
        return audioFiles.stream()
                .filter(audioFile -> audioFile.getLanguage().equalsIgnoreCase(normalized))
                .findFirst()
                .or(() -> audioFiles.stream().filter(audioFile -> "ko".equalsIgnoreCase(audioFile.getLanguage())).findFirst())
                .orElse(audioFiles.get(0));
    }

    private int resolveMonth(Integer month) {
        return month != null ? month : LocalDate.now().getMonthValue();
    }

    private String normalizeLanguage(String language) {
        return language == null || language.isBlank() ? "ko" : language.toLowerCase();
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean supportsOpenApiNormalAudioGuide(Spot spot) {
        return !DB_FALLBACK_NORMAL_AUDIO_SPOT_NAMES.contains(normalizeSpotName(spot.getNameKo()));
    }

    private String normalizeSpotName(String name) {
        return name == null ? "" : name.replaceAll("\\s+", "");
    }

    private record OpenApiAudioGuide(
            OdiiAudioGuideQueryService.OdiiAudioGuideCandidate candidate,
            String language
    ) {
    }

    private record OpenApiLookupResult(
            Optional<OpenApiAudioGuide> guide,
            boolean failed
    ) {
    }
}
