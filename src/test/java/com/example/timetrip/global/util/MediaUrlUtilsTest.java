package com.example.timetrip.global.util;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MediaUrlUtilsTest {

    @Test
    void encodeHttpUrl_encodesRawKoreanAndSpacePath() {
        String url = "https://example.com/collection/character/백제 백성1.png";

        assertThat(MediaUrlUtils.encodeHttpUrl(url))
                .isEqualTo("https://example.com/collection/character/%EB%B0%B1%EC%A0%9C%20%EB%B0%B1%EC%84%B11.png");
    }

    @Test
    void encodeHttpUrl_preservesAlreadyEncodedPath() {
        String url = "https://example.com/collection/character/%EB%B0%B1%EC%A0%9C%20%EB%B0%B1%EC%84%B11.png";

        assertThat(MediaUrlUtils.encodeHttpUrl(url)).isEqualTo(url);
    }

    @Test
    void encodeHttpUrl_encodesLiteralPlusAsPlus() {
        String url = "https://example.com/collection/character/photo+1.png";

        assertThat(MediaUrlUtils.encodeHttpUrl(url))
                .isEqualTo("https://example.com/collection/character/photo+1.png");
    }

    @Test
    void encodeHttpUrl_preservesQueryAndFragment() {
        String url = "https://example.com/collection/백제 백성1.png?version=1#preview";

        assertThat(MediaUrlUtils.encodeHttpUrl(url))
                .isEqualTo("https://example.com/collection/%EB%B0%B1%EC%A0%9C%20%EB%B0%B1%EC%84%B11.png?version=1#preview");
    }
}
