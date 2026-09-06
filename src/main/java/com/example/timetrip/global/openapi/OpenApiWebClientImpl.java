package com.example.timetrip.global.openapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.DefaultUriBuilderFactory;
import reactor.netty.http.Http11SslContextSpec;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;

@Component
public class OpenApiWebClientImpl implements OpenApiWebClient {

    private static final String KOREAN_TOUR_BASE_URL = "https://apis.data.go.kr/B551011/KorService2";
    private static final String ENGLISH_TOUR_BASE_URL = "https://apis.data.go.kr/B551011/EngService2";
    private static final String JAPANESE_TOUR_BASE_URL = "https://apis.data.go.kr/B551011/JpnService2";
    private static final String CHINESE_TOUR_BASE_URL = "https://apis.data.go.kr/B551011/ChsService2";
    private static final String ODII_BASE_URL = "https://apis.data.go.kr/B551011/Odii";

    @Value("${openapi.client.response-timeout-seconds:30}")
    private long responseTimeoutSeconds;

    @Value("${openapi.client.ssl-handshake-timeout-seconds:30}")
    private long sslHandshakeTimeoutSeconds;

    @Override
    public WebClient getKoreanTourWebClient() {
        return getWebClient(KOREAN_TOUR_BASE_URL);
    }

    @Override
    public WebClient getEnglishTourWebClient() {
        return getWebClient(ENGLISH_TOUR_BASE_URL);
    }

    @Override
    public WebClient getJapaneseTourWebClient() {
        return getWebClient(JAPANESE_TOUR_BASE_URL);
    }

    @Override
    public WebClient getChineseTourWebClient() {
        return getWebClient(CHINESE_TOUR_BASE_URL);
    }

    @Override
    public WebClient getOdiiWebClient() {
        return getWebClient(ODII_BASE_URL);
    }

    private WebClient getWebClient(String baseUrl) {
        HttpClient httpClient = HttpClient.create()
                .responseTimeout(resolveTimeout(responseTimeoutSeconds))
                .secure(sslSpec -> sslSpec
                        .sslContext(Http11SslContextSpec.forClient())
                        .handshakeTimeout(resolveTimeout(sslHandshakeTimeoutSeconds)));

        // serviceKey는 이미 URL 인코딩된 값이라, 여기서 다시 인코딩하면 이중 인코딩되어 401이 난다.
        DefaultUriBuilderFactory factory = new DefaultUriBuilderFactory(baseUrl);
        factory.setEncodingMode(DefaultUriBuilderFactory.EncodingMode.NONE);

        return WebClient.builder()
                .uriBuilderFactory(factory)
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .build();
    }

    private Duration resolveTimeout(long timeoutSeconds) {
        return Duration.ofSeconds(Math.max(1, timeoutSeconds));
    }
}
