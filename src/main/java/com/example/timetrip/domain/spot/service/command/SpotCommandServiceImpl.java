package com.example.timetrip.domain.spot.service.command;

import com.example.timetrip.domain.spot.converter.SpotConverter;
import com.example.timetrip.domain.spot.dto.SpotRequestDTO;
import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.spot.service.query.AddressQueryService;
import com.example.timetrip.global.translation.TranslationClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SpotCommandServiceImpl implements SpotCommandService {

    private final SpotRepository spotRepository;
    private final AddressQueryService addressQueryService;
    private final TranslationClient translationClient;

    @Override
    public SpotResponseDTO.SpotResponse create(SpotRequestDTO.SpotCreateRequest request) {
        List<SpotResponseDTO.AddressSearchResponse> results = addressQueryService.search(request.query());
        if (results.isEmpty()) {
            throw new IllegalArgumentException("장소를 찾을 수 없습니다: " + request.query());
        }
        SpotResponseDTO.AddressSearchResponse resolved = results.get(0);

        // 요청에 언어별 이름이 없으면 국문 이름을 DeepL로 기계번역해서 채운다. 주소는 번역하지 않고 국문 그대로 둔다.
        String nameEn = request.nameEn() != null ? request.nameEn() : translationClient.translate(resolved.placeName(), "EN-US");
        String nameJp = request.nameJp() != null ? request.nameJp() : translationClient.translate(resolved.placeName(), "JA");
        String nameZh = request.nameZh() != null ? request.nameZh() : translationClient.translate(resolved.placeName(), "ZH");

        Spot spot = Spot.builder()
                .nameKo(resolved.placeName())
                .nameEn(nameEn)
                .nameJp(nameJp)
                .nameZh(nameZh)
                .latitude(resolved.latitude())
                .longitude(resolved.longitude())
                .address(resolved.address())
                .thumbnailUrl(request.thumbnailUrl())
                .spotType(request.spotType())
                .build();

        return SpotConverter.toSpotResponse(spotRepository.save(spot));
    }

    @Override
    public SpotResponseDTO.SpotResponse registerByContentId(SpotRequestDTO.SpotRegisterRequest request) {
        SpotResponseDTO.TourDetailResponse detail = addressQueryService.getDetail(request.contentId());
        if (detail == null) {
            throw new IllegalArgumentException("장소를 찾을 수 없습니다: contentId=" + request.contentId());
        }

        Spot spot = Spot.builder()
                .nameKo(request.nameKo())
                .nameEn(request.nameEn())
                .nameJp(request.nameJp())
                .nameZh(request.nameZh())
                .latitude(detail.latitude())
                .longitude(detail.longitude())
                .address(detail.address())
                .thumbnailUrl(detail.thumbnailUrl())
                .spotType(request.spotType())
                .build();

        return SpotConverter.toSpotResponse(spotRepository.save(spot));
    }

    @Override
    public SpotResponseDTO.SpotResponse update(Long id, SpotRequestDTO.SpotUpdateRequest request) {
        Spot spot = spotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("스팟을 찾을 수 없습니다: id=" + id));

        spot.update(request.nameKo(), request.nameEn(), request.nameJp(), request.nameZh(),
                request.latitude(), request.longitude(), request.address(),
                request.thumbnailUrl(), request.spotType());

        return SpotConverter.toSpotResponse(spot);
    }

    @Override
    public SpotResponseDTO.SpotBulkCreateResponse createBulk(List<SpotRequestDTO.SpotCreateRequest> requests) {
        List<SpotResponseDTO.SpotResponse> created = new ArrayList<>();
        List<SpotResponseDTO.SpotBulkCreateResponse.Failure> failed = new ArrayList<>();

        for (SpotRequestDTO.SpotCreateRequest request : requests) {
            try {
                created.add(create(request));
            } catch (Exception e) {
                failed.add(new SpotResponseDTO.SpotBulkCreateResponse.Failure(request.query(), e.getMessage()));
            }
        }

        return new SpotResponseDTO.SpotBulkCreateResponse(created, failed);
    }
}
