package com.example.timetrip.global.common;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.io.IOException;

/**
 * PATCH 요청에서 "필드를 안 보냄(변경 안 함)"과 "필드를 null로 보냄(값 지움)"을 구분하기 위한 래퍼.
 * JSON에 키가 아예 없으면 이 타입의 필드 자체가 null이 되고(변경 안 함),
 * 키가 있으면 값이 null이어도 non-null 인스턴스로 역직렬화된다(값 지움).
 */
@JsonDeserialize(using = PatchableString.Deserializer.class)
public record PatchableString(String value) {

    public static PatchableString of(String value) {
        return new PatchableString(value);
    }

    static class Deserializer extends JsonDeserializer<PatchableString> {
        @Override
        public PatchableString deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            return PatchableString.of(p.getValueAsString());
        }

        @Override
        public PatchableString getNullValue(DeserializationContext ctxt) {
            return PatchableString.of(null);
        }
    }
}
