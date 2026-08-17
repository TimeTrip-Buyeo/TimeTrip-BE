package com.example.timetrip.global.openapi;

import org.springframework.web.reactive.function.client.WebClient;

public interface OpenApiWebClient {

    WebClient getKoreanTourWebClient();

    WebClient getEnglishTourWebClient();

    WebClient getJapaneseTourWebClient();

    WebClient getChineseTourWebClient();

    WebClient getOdiiWebClient();
}
