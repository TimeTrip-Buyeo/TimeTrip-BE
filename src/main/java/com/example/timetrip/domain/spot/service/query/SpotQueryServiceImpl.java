package com.example.timetrip.domain.spot.service.query;

import com.example.timetrip.domain.spot.converter.SpotConverter;
import com.example.timetrip.domain.spot.dto.SpotResponseDTO;
import com.example.timetrip.domain.spot.exception.SpotErrorCode;
import com.example.timetrip.domain.spot.exception.SpotException;
import com.example.timetrip.domain.spot.repository.SpotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SpotQueryServiceImpl implements SpotQueryService {

    private final SpotRepository spotRepository;

    @Override
    public List<SpotResponseDTO.SpotResponse> getAll() {
        return spotRepository.findAllByOrderByIdAsc().stream()
                .map(SpotConverter::toSpotResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SpotResponseDTO.SpotDetailResponse getById(Long id) {
        return spotRepository.findById(id)
                .map(SpotConverter::toSpotDetailResponse)
                .orElseThrow(() -> new SpotException(SpotErrorCode.SPOT_NOT_FOUND));
    }
}
