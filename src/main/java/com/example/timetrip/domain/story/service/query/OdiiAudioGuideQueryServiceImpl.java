package com.example.timetrip.domain.story.service.query;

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

    private final OpenApiWebClient openApiWebClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${openapi.tour.serviceKey}")
    private String serviceKey;

    @Override
    public List<OdiiAudioGuideCandidate> findNearbyKoreanStories(
            double latitude,
            double longitude,
            int radiusMeters,
            int numOfRows
    ) {
        String encodedServiceKey = URLEncoder.encode(serviceKey, StandardCharsets.UTF_8);

        String body = openApiWebClient.getOdiiWebClient().get()
                .uri(uriBuilder -> uriBuilder
                        .path("/storyLocationBasedList")
                        .queryParam("serviceKey", encodedServiceKey)
                        .queryParam("MobileOS", "AND")
                        .queryParam("MobileApp", "TimeTrip")
                        .queryParam("_type", "json")
                        .queryParam("langCode", "ko")
                        .queryParam("mapX", longitude)
                        .queryParam("mapY", latitude)
                        .queryParam("radius", radiusMeters)
                        .queryParam("numOfRows", numOfRows)
                        .queryParam("pageNo", 1)
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .block(REQUEST_TIMEOUT);

        if (body == null || body.isBlank()) {
            return List.of();
        }

        JsonNode root;
        try {
            root = objectMapper.readTree(body);
        } catch (Exception e) {
            throw new IllegalStateException("관광공사 Odii Open API 응답 파싱에 실패했습니다.", e);
        }

        JsonNode itemNode = root.path("response").path("body").path("items").path("item");
        List<OdiiAudioGuideCandidate> candidates = new ArrayList<>();
        if (itemNode.isArray()) {
            itemNode.forEach(item -> addIfValid(candidates, item));
        } else if (itemNode.isObject()) {
            addIfValid(candidates, itemNode);
        }
        return candidates;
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

    private Integer firstInteger(JsonNode item, String... fieldNames) {
        for (String fieldName : fieldNames) {
            JsonNode value = item.path(fieldName);
            if (value.isInt() || value.isLong()) {
                return value.asInt();
            }
            if (value.isTextual() && !isBlank(value.asText())) {
                try {
                    return Integer.parseInt(value.asText().replaceAll("[^0-9]", ""));
                } catch (NumberFormatException ignored) {
                    return null;
                }
            }
        }
        return null;
    }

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
                    return null;
                }
            }
        }
        return null;
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
