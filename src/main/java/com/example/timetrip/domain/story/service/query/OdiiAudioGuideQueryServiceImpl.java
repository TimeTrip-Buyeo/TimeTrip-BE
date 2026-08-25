package com.example.timetrip.domain.story.service.query;

import com.example.timetrip.global.openapi.OpenApiJsonSupport;
import com.example.timetrip.global.openapi.OpenApiWebClient;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OdiiAudioGuideQueryServiceImpl implements OdiiAudioGuideQueryService {

    private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(10);
    private static final String DEFAULT_LANGUAGE = "ko";

    private final OpenApiWebClient openApiWebClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${openapi.tour.serviceKey}")
    private String serviceKey;

    @Override
    public List<OdiiAudioGuideCandidate> findNearbyStories(
            double latitude,
            double longitude,
            int radiusMeters,
            int numOfRows,
            String language
    ) {
        String encodedServiceKey = URLEncoder.encode(serviceKey, StandardCharsets.UTF_8);
        String odiiLanguageCode = toOdiiLanguageCode(language);

        String body = openApiWebClient.getOdiiWebClient().get()
                .uri(uriBuilder -> uriBuilder
                        .path("/storyLocationBasedList")
                        .queryParam("serviceKey", encodedServiceKey)
                        .queryParam("MobileOS", "AND")
                        .queryParam("MobileApp", "TimeTrip")
                        .queryParam("_type", "json")
                        .queryParam("langCode", odiiLanguageCode)
                        .queryParam("mapX", longitude)
                        .queryParam("mapY", latitude)
                        .queryParam("radius", radiusMeters)
                        .queryParam("arrange", "E")
                        .queryParam("numOfRows", numOfRows)
                        .queryParam("pageNo", 1)
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .block(REQUEST_TIMEOUT);

        if (body == null || body.isBlank()) {
            return List.of();
        }

        JsonNode root = OpenApiJsonSupport.parseJson(objectMapper, body, "관광공사 Odii Open API 응답 파싱에 실패했습니다.");

        List<OdiiAudioGuideCandidate> candidates = new ArrayList<>();
        for (JsonNode item : OpenApiJsonSupport.extractItems(root)) {
            addIfValid(candidates, item);
        }
        return candidates;
    }

    private String toOdiiLanguageCode(String language) {
        if (language == null || language.isBlank()) {
            return DEFAULT_LANGUAGE;
        }
        String normalized = language.toLowerCase();
        return switch (normalized) {
            case "ko", "en", "ja" -> normalized;
            case "zh", "cn1" -> "cn1";
            default -> DEFAULT_LANGUAGE;
        };
    }

    private void addIfValid(List<OdiiAudioGuideCandidate> candidates, JsonNode item) {
        String title = firstText(item, "title", "stitle", "storyTitle", "audioTitle", "name");
        String script = firstText(item, "script", "storyText", "storyContent", "content", "overview", "expText");
        String audioUrl = firstText(item, "audioUrl", "audioURL", "audioFileUrl", "audiofileUrl", "fileUrl", "mp3Url");

        if (isBlank(title) && isBlank(script) && isBlank(audioUrl)) {
            return;
        }

        candidates.add(new OdiiAudioGuideCandidate(
                firstText(item, "stid", "storyId", "tid", "contentid", "contentId"),
                title,
                script,
                audioUrl,
                firstInteger(item, "playTime", "duration", "durationSec", "audioTime"),
                firstDouble(item, "dist", "distance", "distanceMeters")
        ));
    }

    private String firstText(JsonNode item, String... fieldNames) {
        for (String fieldName : fieldNames) {
            String value = item.path(fieldName).asText(null);
            if (!isBlank(value)) {
                return value;
            }
        }
        return null;
    }

    // 후보 필드명 중 하나라도 파싱 가능한 값을 주면 그 값을 쓴다.
    // 앞선 필드명이 텍스트인데 숫자로 파싱이 안 되더라도, 그 필드만 건너뛰고
    // 나머지 필드명을 계속 확인해야 한다(여기서 바로 null을 반환하면 뒤에 있는
    // 유효한 필드 값을 놓치게 된다).
    private Integer firstInteger(JsonNode item, String... fieldNames) {
        for (String fieldName : fieldNames) {
            JsonNode value = item.path(fieldName);
            if (value.isInt() || value.isLong()) {
                return value.asInt();
            }
            if (value.isTextual() && !isBlank(value.asText())) {
                try {
                    String digitsOnly = value.asText().replaceAll("[^0-9]", "");
                    if (!digitsOnly.isEmpty()) {
                        return Integer.parseInt(digitsOnly);
                    }
                } catch (NumberFormatException ignored) {
                    // 이 필드명은 숫자로 못 바꾸니 다음 필드명으로 계속 진행한다.
                }
            }
        }
        return null;
    }

    // firstInteger와 동일한 이유로, 파싱 실패한 필드는 건너뛰고 나머지 필드명을 계속 확인한다.
    private Double firstDouble(JsonNode item, String... fieldNames) {
        for (String fieldName : fieldNames) {
            JsonNode value = item.path(fieldName);
            if (value.isNumber()) {
                return value.asDouble();
            }
            if (value.isTextual() && !isBlank(value.asText())) {
                try {
                    return Double.parseDouble(value.asText());
                } catch (NumberFormatException ignored) {
                    // 이 필드명은 숫자로 못 바꾸니 다음 필드명으로 계속 진행한다.
                }
            }
        }
        return null;
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
