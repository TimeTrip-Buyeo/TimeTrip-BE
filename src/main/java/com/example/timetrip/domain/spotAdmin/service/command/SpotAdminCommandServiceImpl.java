package com.example.timetrip.domain.spotAdmin.service.command;

import com.example.timetrip.domain.spot.converter.SpotConverter;
import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spot.entity.Spot;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminResponseDTO;
import com.example.timetrip.domain.spotAdmin.service.query.AddressQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpotAdminCommandServiceImpl implements SpotAdminCommandService {

    private final SpotRepository spotRepository;
    private final AddressQueryService addressQueryService;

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
}
