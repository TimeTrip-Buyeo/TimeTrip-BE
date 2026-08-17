package com.example.timetrip.global.openapi;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

/**
 * 관광공사 Open API류(KorService2/EngService2/.../Odii) 응답은 모두
 * response.body.items.item 경로에 결과가 들어있고, 결과가 없으면 "",
 * 1건이면 객체, 2건 이상이면 배열로 내려오는 동일한 규칙을 따른다.
 * 이 파싱/순회 보일러플레이트가 여러 서비스에서 반복되는 것을 피하기 위한 공통 유틸.
 */
public final class OpenApiJsonSupport {

    private OpenApiJsonSupport() {
    }

    // WebClient(WebFlux)는 기본 디코더가 Jackson 3(tools.jackson)이라
    // com.fasterxml.jackson의 JsonNode로 bodyToMono를 직접 받으면 타입 불일치로 500이 난다.
    // 문자열로 받아서 우리가 쓰는 ObjectMapper로 직접 파싱해야 한다.
    public static JsonNode parseJson(ObjectMapper objectMapper, String body, String errorMessage) {
        try {
            return objectMapper.readTree(body);
        } catch (Exception e) {
            throw new IllegalStateException(errorMessage, e);
        }
    }

    // items는 결과가 없으면 "", 1건이면 객체, 2건 이상이면 배열로 내려온다.
    public static List<JsonNode> extractItems(JsonNode root) {
        JsonNode itemNode = root.path("response").path("body").path("items").path("item");

        List<JsonNode> items = new ArrayList<>();
        if (itemNode.isArray()) {
            itemNode.forEach(items::add);
        } else if (itemNode.isObject()) {
            items.add(itemNode);
        }
        return items;
    }
}
