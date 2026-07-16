package com.example.timetrip.domain.spot.service;

import com.example.timetrip.domain.spot.dto.response.AddressSearchResponse;
import com.example.timetrip.domain.spot.dto.request.SpotCreateRequest;
import com.example.timetrip.domain.spot.dto.request.SpotRegisterRequest;
import com.example.timetrip.domain.spot.dto.request.SpotUpdateRequest;
import com.example.timetrip.domain.spot.dto.response.SpotBulkCreateResponse;
import com.example.timetrip.domain.spot.dto.response.SpotResponse;
import com.example.timetrip.domain.spot.dto.response.TourDetailResponse;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.global.translation.TranslationClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SpotService {

    private final SpotRepository spotRepository;
    private final AddressSearchService addressSearchService;
    private final TranslationClient translationClient;

    public List<SpotResponse> getAll() {
        return spotRepository.findAllByOrderByIdAsc().stream()
                .map(SpotResponse::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public SpotResponse create(SpotCreateRequest request) {
        List<AddressSearchResponse> results = addressSearchService.search(request.query());
        if (results.isEmpty()) {
            throw new IllegalArgumentException("장소를 찾을 수 없습니다: " + request.query());
        }
        AddressSearchResponse resolved = results.get(0);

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

        return SpotResponse.from(spotRepository.save(spot));
    }

    @Transactional
    public SpotResponse registerByContentId(SpotRegisterRequest request) {
        TourDetailResponse detail = addressSearchService.getDetail(request.contentId());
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

        return SpotResponse.from(spotRepository.save(spot));
    }

    @Transactional
    public SpotResponse update(Long id, SpotUpdateRequest request) {
        Spot spot = spotRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("스팟을 찾을 수 없습니다: id=" + id));

        spot.update(request.nameKo(), request.nameEn(), request.nameJp(), request.nameZh(),
                request.latitude(), request.longitude(), request.address(),
                request.thumbnailUrl(), request.spotType());

        return SpotResponse.from(spot);
    }

    @Transactional
    public SpotBulkCreateResponse createBulk(List<SpotCreateRequest> requests) {
        List<SpotResponse> created = new ArrayList<>();
        List<SpotBulkCreateResponse.Failure> failed = new ArrayList<>();

        for (SpotCreateRequest request : requests) {
            try {
                created.add(create(request));
            } catch (Exception e) {
                failed.add(new SpotBulkCreateResponse.Failure(request.query(), e.getMessage()));
            }
        }

        return new SpotBulkCreateResponse(created, failed);
    }
}
