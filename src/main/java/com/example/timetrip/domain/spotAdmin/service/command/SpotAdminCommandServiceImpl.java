package com.example.timetrip.domain.spotAdmin.service.command;

import com.example.timetrip.domain.spot.converter.SpotConverter;
import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.story.entity.AudioFile;
import com.example.timetrip.domain.story.entity.Story;
import com.example.timetrip.domain.story.repository.AudioFileRepository;
import com.example.timetrip.domain.story.repository.StoryRepository;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminResponseDTO;
import com.example.timetrip.domain.spotAdmin.service.query.AddressQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SpotAdminCommandServiceImpl implements SpotAdminCommandService {

    private static final int NORMAL_STORY_SYNC_MAX_THREADS = 4;

    private final SpotRepository spotRepository;
    private final AddressQueryService addressQueryService;
    private final StoryRepository storyRepository;
    private final AudioFileRepository audioFileRepository;
    private final NormalStorySyncItemProcessor normalStorySyncItemProcessor;

    @Override
    @Transactional
    public SpotResponseDTO.SpotDetailResponse create(SpotAdminRequestDTO.SpotCreateRequest request) {
        List<SpotAdminResponseDTO.AddressSearchResponse> results = addressQueryService.search(request.query());
        if (results.isEmpty()) {
            throw new IllegalArgumentException("장소를 찾을 수 없습니다: " + request.query());
        }
        SpotAdminResponseDTO.AddressSearchResponse resolved = results.get(0);

        Spot spot = Spot.builder()
                .nameKo(resolved.placeName())
                .nameEn(request.nameEn())
                .nameJp(request.nameJp())
                .nameZh(request.nameZh())
                .location(Spot.toPoint(resolved.latitude(), resolved.longitude()))
                .address(resolved.address())
                .thumbnailUrl(request.thumbnailUrl())
                .spotType(request.spotType())
                .build();

        return SpotConverter.toSpotDetailResponse(spotRepository.save(spot));
    }

    @Override
    @Transactional
    public SpotResponseDTO.SpotDetailResponse registerByContentId(SpotAdminRequestDTO.SpotRegisterRequest request) {
        SpotAdminResponseDTO.TourDetailResponse detail = addressQueryService.getDetail(request.contentId());
        if (detail == null) {
            throw new IllegalArgumentException("장소를 찾을 수 없습니다: contentId=" + request.contentId());
        }

        Spot spot = Spot.builder()
                .nameKo(request.nameKo())
                .nameEn(request.nameEn())
                .nameJp(request.nameJp())
                .nameZh(request.nameZh())
                .location(Spot.toPoint(detail.latitude(), detail.longitude()))
                .address(detail.address())
                .thumbnailUrl(detail.thumbnailUrl())
                .spotType(request.spotType())
                .build();

        return SpotConverter.toSpotDetailResponse(spotRepository.save(spot));
    }

    // 이 메서드 자체는 @Transactional이 아니다. 스팟마다 실제 쓰기(Odii 호출 + 저장)는
    // NormalStorySyncItemProcessor#syncOne이 REQUIRES_NEW로 별도 트랜잭션을 열어 처리하므로,
    // 스팟 하나가 실패해도 이미 처리된 다른 스팟들의 결과가 롤백되지 않는다.
    @Override
    public SpotAdminResponseDTO.NormalStorySyncResponse syncNormalStories(SpotAdminRequestDTO.NormalStorySyncRequest request) {
        SpotAdminRequestDTO.NormalStorySyncRequest resolvedRequest = request == null
                ? new SpotAdminRequestDTO.NormalStorySyncRequest(null, null, null)
                : request;

        List<Spot> spots = spotRepository.findAllByOrderByIdAsc();
        List<Long> spotIds = spots.stream().map(Spot::getId).toList();

        // 스팟마다 개별 쿼리를 날리는 대신, 필요한 기존 NORMAL 스토리/한국어 오디오 파일을
        // 한 번의 배치 조회로 미리 읽어와 맵으로 들고 있는다.
        Map<Long, Story> normalStoryBySpotId = spotIds.isEmpty()
                ? Map.of()
                : storyRepository
                        .findAllBySpotIdInAndStoryTypeOrderByIdAsc(spotIds, Story.StoryType.NORMAL)
                        .stream()
                        .collect(Collectors.toMap(
                                story -> story.getSpot().getId(),
                                Function.identity(),
                                (first, duplicate) -> first
                        ));

        List<Long> existingStoryIds = normalStoryBySpotId.values().stream().map(Story::getId).toList();
        Map<Long, String> koreanAudioUrlByStoryId = existingStoryIds.isEmpty()
                ? Map.of()
                : audioFileRepository
                        .findAllByStoryIdInAndLanguageIgnoreCase(existingStoryIds, "ko")
                        .stream()
                        .collect(Collectors.toMap(
                                audioFile -> audioFile.getStory().getId(),
                                AudioFile::getFilePath,
                                (first, duplicate) -> first
                        ));

        ExecutorService executor = Executors.newFixedThreadPool(Math.min(NORMAL_STORY_SYNC_MAX_THREADS, Math.max(1, spots.size())));
        List<SpotAdminResponseDTO.NormalStorySyncItem> results;
        try {
            List<CompletableFuture<SpotAdminResponseDTO.NormalStorySyncItem>> futures = new ArrayList<>();
            for (Spot spot : spots) {
                Story existing = normalStoryBySpotId.get(spot.getId());
                boolean hasExistingContent = existing != null && hasText(existing.getContentKo());
                String existingKoreanAudioUrl = existing == null ? null : koreanAudioUrlByStoryId.get(existing.getId());

                futures.add(CompletableFuture.supplyAsync(
                        () -> syncOneSafely(spot, existing, hasExistingContent, existingKoreanAudioUrl, resolvedRequest),
                        executor
                ));
            }
            results = futures.stream()
                    .map(CompletableFuture::join)
                    .sorted(Comparator.comparing(SpotAdminResponseDTO.NormalStorySyncItem::spotId))
                    .toList();
        } finally {
            executor.shutdown();
        }

        return new SpotAdminResponseDTO.NormalStorySyncResponse(
                spots.size(),
                countByStatus(results, SpotAdminResponseDTO.SyncStatus.CREATED),
                countByStatus(results, SpotAdminResponseDTO.SyncStatus.UPDATED),
                countByStatus(results, SpotAdminResponseDTO.SyncStatus.SKIPPED_EXISTS),
                countByStatus(results, SpotAdminResponseDTO.SyncStatus.NOT_FOUND),
                countByStatus(results, SpotAdminResponseDTO.SyncStatus.FAILED),
                results
        );
    }

    private SpotAdminResponseDTO.NormalStorySyncItem syncOneSafely(
            Spot spot,
            Story existing,
            boolean hasExistingContent,
            String existingKoreanAudioUrl,
            SpotAdminRequestDTO.NormalStorySyncRequest request
    ) {
        try {
            return normalStorySyncItemProcessor.syncOne(
                    spot,
                    existing == null ? null : existing.getId(),
                    hasExistingContent,
                    existingKoreanAudioUrl,
                    request
            );
        } catch (Exception e) {
            return new SpotAdminResponseDTO.NormalStorySyncItem(
                    spot.getId(),
                    spot.getNameKo(),
                    existing == null ? null : existing.getId(),
                    null,
                    null,
                    null,
                    SpotAdminResponseDTO.SyncStatus.FAILED,
                    "동기화 중 오류가 발생해 이 스팟은 건너뛰었습니다: " + e.getMessage()
            );
        }
    }

    private int countByStatus(
            List<SpotAdminResponseDTO.NormalStorySyncItem> results,
            SpotAdminResponseDTO.SyncStatus status
    ) {
        return (int) results.stream()
                .filter(result -> result.status() == status)
                .count();
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
