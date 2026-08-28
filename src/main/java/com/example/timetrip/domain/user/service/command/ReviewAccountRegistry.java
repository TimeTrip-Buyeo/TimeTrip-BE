package com.example.timetrip.domain.user.service.command;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

// Google Play 심사/공모전 심사용 고정 계정 목록. app.dev-login.accounts를
// "아이디:비밀번호:email,아이디:비밀번호:email,..." 형식으로 파싱해 들고 있는다.
// 아이디/비밀번호에 ':', ','는 사용할 수 없다.
@Slf4j
@Component
public class ReviewAccountRegistry {

    public record ReviewAccount(String password, String email) {
    }

    private final Map<String, ReviewAccount> accounts;

    public ReviewAccountRegistry(@Value("${app.dev-login.accounts:}") String raw) {
        Map<String, ReviewAccount> parsed = new HashMap<>();
        if (StringUtils.hasText(raw)) {
            for (String rawEntry : raw.split(",")) {
                String entry = rawEntry.trim();
                if (entry.isEmpty()) {
                    continue;
                }

                String[] parts = entry.split(":", 3);
                if (parts.length != 3 || !StringUtils.hasText(parts[0])
                        || !StringUtils.hasText(parts[1]) || !StringUtils.hasText(parts[2])) {
                    log.warn("[SECURITY] app.dev-login.accounts 항목을 파싱할 수 없어 건너뜁니다. "
                            + "\"아이디:비밀번호:email\" 형식인지 확인하세요.");
                    continue;
                }

                String loginId = parts[0].trim();
                if (parsed.putIfAbsent(loginId, new ReviewAccount(parts[1], parts[2].trim())) != null) {
                    log.warn("[SECURITY] app.dev-login.accounts에 중복된 아이디가 있어 건너뜁니다: 첫 항목만 사용됩니다.");
                }
            }
        }
        this.accounts = Map.copyOf(parsed);
    }

    public Optional<ReviewAccount> find(String loginId) {
        return Optional.ofNullable(accounts.get(loginId));
    }
}
