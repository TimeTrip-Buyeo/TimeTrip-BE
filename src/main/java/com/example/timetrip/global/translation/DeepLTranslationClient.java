package com.example.timetrip.global.translation;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Slf4j
@Component
public class DeepLTranslationClient implements TranslationClient {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(10);

    @Value("${translate.deepl.apiKey:}")
    private String apiKey;

    private WebClient webClient;
    private boolean enabled;

    @PostConstruct
    private void init() {
        enabled = !apiKey.isBlank();
        if (!enabled) {
            log.warn("translate.deepl.apiKey가 설정되지 않았습니다. 자동 번역 없이 이름 필드가 null로 저장됩니다.");
            return;
        }

        // Free 플랜 키는 ":fx"로 끝나고, api-free.deepl.com 엔드포인트를 써야 한다.
        String baseUrl = apiKey.endsWith(":fx")
                ? "https://api-free.deepl.com"
                : "https://api.deepl.com";

        webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Authorization", "DeepL-Auth-Key " + apiKey)
                .build();
    }

    @Override
    public String translate(String text, String targetLang) {
        if (!enabled || text == null || text.isBlank()) {
            return null;
        }

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("text", text);
        form.add("target_lang", targetLang);
        form.add("source_lang", "KO");

        // WebClient(WebFlux)의 기본 Jackson 3 디코더와 com.fasterxml.jackson DTO 간 타입 불일치를 피하기 위해
        // 문자열로 받아서 직접 파싱한다 (AddressQueryServiceImpl와 동일한 패턴).
        String body = webClient.post()
                .uri("/v2/translate")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(BodyInserters.fromFormData(form))
                .retrieve()
                .bodyToMono(String.class)
                .onErrorResume(e -> Mono.empty())
                .block(REQUEST_TIMEOUT);

        if (body == null) {
            return null;
        }

        try {
            JsonNode translations = OBJECT_MAPPER.readTree(body).path("translations");
            if (translations.isArray() && !translations.isEmpty()) {
                return translations.get(0).path("text").asText(null);
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }
}
