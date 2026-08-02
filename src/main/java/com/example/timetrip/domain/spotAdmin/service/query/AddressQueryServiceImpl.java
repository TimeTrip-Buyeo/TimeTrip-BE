package com.example.timetrip.domain.spotAdmin.service.query;

import com.example.timetrip.domain.spotAdmin.dto.SpotAdminRequestDTO;
import com.example.timetrip.domain.spotAdmin.dto.SpotAdminResponseDTO;
import com.example.timetrip.global.openapi.OpenApiWebClient;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressQueryServiceImpl implements AddressQueryService {

    private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(10);

    private final OpenApiWebClient openApiWebClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${openapi.tour.serviceKey}")
    private String serviceKey;

    @Override
    public List<SpotAdminResponseDTO.AddressSearchResponse> search(String query) {
        // uriBuilderFactory가 EncodingMode.NONE이라 serviceKey/keyword 모두 직접 인코딩해야 한다.
        String encodedServiceKey = URLEncoder.encode(serviceKey, StandardCharsets.UTF_8);
        String encodedKeyword = URLEncoder.encode(query, StandardCharsets.UTF_8);

        String body = openApiWebClient.getKoreanTourWebClient().get()
                .uri(uriBuilder -> uriBuilder
                        .path("/searchKeyword2")
                        .queryParam("serviceKey", encodedServiceKey)
                        .queryParam("MobileOS", "AND")
                        .queryParam("MobileApp", "TimeTrip")
                        .queryParam("_type", "json")
                        .queryParam("keyword", encodedKeyword)
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .block(REQUEST_TIMEOUT);

        if (body == null) {
            return List.of();
        }

        // WebClient(WebFlux)는 기본 디코더가 Jackson 3(tools.jackson)이라
        // com.fasterxml.jackson의 JsonNode로 bodyToMono를 직접 받으면 타입 불일치로 500이 난다.
        // 문자열로 받아서 우리가 쓰는 ObjectMapper로 직접 파싱한다.
        JsonNode root;
        try {
            root = objectMapper.readTree(body);
        } catch (Exception e) {
            throw new IllegalStateException("관광공사 Open API 응답 파싱에 실패했습니다.", e);
        }

        // items is "" when there are no results, and a bare object (not an array) when there is exactly one.
        JsonNode itemNode = root.path("response").path("body").path("items").path("item");

        List<SpotAdminResponseDTO.AddressSearchResponse> results = new ArrayList<>();
        if (itemNode.isArray()) {
            itemNode.forEach(item -> addIfValid(results, item));
        } else if (itemNode.isObject()) {
            addIfValid(results, itemNode);
        }
        return results;
    }

    @Override
    public SpotAdminResponseDTO.TourDetailResponse getDetail(String contentId) {
        // uriBuilderFactory가 EncodingMode.NONE이라 serviceKey를 직접 인코딩해야 한다. contentId는 숫자라 인코딩 불필요.
        String encodedServiceKey = URLEncoder.encode(serviceKey, StandardCharsets.UTF_8);

        String body = openApiWebClient.getKoreanTourWebClient().get()
                .uri(uriBuilder -> uriBuilder
                        .path("/detailCommon2")
                        .queryParam("serviceKey", encodedServiceKey)
                        .queryParam("MobileOS", "AND")
                        .queryParam("MobileApp", "TimeTrip")
                        .queryParam("_type", "json")
                        .queryParam("contentId", contentId)
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .block(REQUEST_TIMEOUT);

        if (body == null) {
            return null;
        }

        JsonNode root;
        try {
            root = objectMapper.readTree(body);
        } catch (Exception e) {
            throw new IllegalStateException("관광공사 Open API 응답 파싱에 실패했습니다.", e);
        }

        // items는 존재하지 않는 contentId면 "", 있으면 원소 1개짜리 배열로 내려온다.
        JsonNode item = root.path("response").path("body").path("items").path("item");
        if (item.isArray()) {
            item = item.isEmpty() ? null : item.get(0);
        }
        if (item == null || !item.isObject()) {
            return null;
        }

        String mapX = item.path("mapx").asText(null);
        String mapY = item.path("mapy").asText(null);
        if (mapX == null || mapX.isBlank() || mapY == null || mapY.isBlank()) {
            return null;
        }

        String firstImage = item.path("firstimage").asText(null);
        return new SpotAdminResponseDTO.TourDetailResponse(
                item.path("contentid").asText(null),
                item.path("addr1").asText(null),
                Double.parseDouble(mapY),
                Double.parseDouble(mapX),
                (firstImage == null || firstImage.isBlank()) ? null : firstImage
        );
    }

    // 언어별 TourAPI(EngService2/JpnService2/ChsService2)는 KorService2와 contentId 체계가 달라
    // 이름으로 직접 매칭할 수 없다. 대신 좌표 기준으로 후보를 찾아 사람이 고르게 한다.
    @Override
    public List<SpotAdminResponseDTO.NearbyNameCandidate> searchNearby(SpotAdminRequestDTO.TourLanguage language, double latitude, double longitude, int radius) {
        String encodedServiceKey = URLEncoder.encode(serviceKey, StandardCharsets.UTF_8);
        WebClient client = tourWebClientFor(language);

        String body = client.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/locationBasedList2")
                        .queryParam("serviceKey", encodedServiceKey)
                        .queryParam("MobileOS", "AND")
                        .queryParam("MobileApp", "TimeTrip")
                        .queryParam("_type", "json")
                        .queryParam("mapX", longitude)
                        .queryParam("mapY", latitude)
                        .queryParam("radius", radius)
                        .queryParam("arrange", "E")
                        .queryParam("numOfRows", 20)
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .block(REQUEST_TIMEOUT);

        if (body == null) {
            return List.of();
        }

        JsonNode root;
        try {
            root = objectMapper.readTree(body);
        } catch (Exception e) {
            throw new IllegalStateException("관광공사 Open API 응답 파싱에 실패했습니다.", e);
        }

        JsonNode itemNode = root.path("response").path("body").path("items").path("item");

        List<SpotAdminResponseDTO.NearbyNameCandidate> results = new ArrayList<>();
        if (itemNode.isArray()) {
            itemNode.forEach(item -> addNearbyIfValid(results, item));
        } else if (itemNode.isObject()) {
            addNearbyIfValid(results, itemNode);
        }
        return results;
    }

    private WebClient tourWebClientFor(SpotAdminRequestDTO.TourLanguage language) {
        return switch (language) {
            case EN -> openApiWebClient.getEnglishTourWebClient();
            case JP -> openApiWebClient.getJapaneseTourWebClient();
            case ZH -> openApiWebClient.getChineseTourWebClient();
        };
    }

    private void addNearbyIfValid(List<SpotAdminResponseDTO.NearbyNameCandidate> results, JsonNode item) {
        String title = item.path("title").asText(null);
        if (title == null || title.isBlank()) {
            return;
        }
        results.add(new SpotAdminResponseDTO.NearbyNameCandidate(
                item.path("contentid").asText(null),
                title,
                item.path("dist").asDouble(0)
        ));
    }

    private void addIfValid(List<SpotAdminResponseDTO.AddressSearchResponse> results, JsonNode item) {
        String mapX = item.path("mapx").asText(null);
        String mapY = item.path("mapy").asText(null);
        if (mapX == null || mapX.isBlank() || mapY == null || mapY.isBlank()) {
            return;
        }

        results.add(new SpotAdminResponseDTO.AddressSearchResponse(
                item.path("contentid").asText(null),
                item.path("title").asText(null),
                item.path("addr1").asText(null),
                Double.parseDouble(mapY),
                Double.parseDouble(mapX)
        ));
    }
}
