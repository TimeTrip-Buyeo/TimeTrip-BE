package com.example.timetrip.global.translation;

public interface TranslationClient {

    /**
     * text를 targetLang(DeepL 언어 코드, 예: EN-US, JA, ZH)으로 번역한다.
     * 번역에 실패하면 null을 반환한다.
     */
    String translate(String text, String targetLang);
}
