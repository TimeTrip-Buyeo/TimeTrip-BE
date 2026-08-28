package com.example.timetrip.domain.user.service.command;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

// Google Play 심사/공모전 심사용 고정 계정 목록. app.dev-login.accounts를
// "아이디:비밀번호:email,아이디:비밀번호:email,..." 형식으로 파싱해 들고 있는다.
// 아이디/비밀번호에 ':', ','는 사용할 수 없다.
@Component
public class ReviewAccountRegistry {

    public record ReviewAccount(String password, String email) {
    }

    private final Map<String, ReviewAccount> accounts;

    public ReviewAccountRegistry(@Value("${app.dev-login.accounts:}") String raw) {
        Map<String, ReviewAccount> parsed = new HashMap<>();
        if (StringUtils.hasText(raw)) {
            for (String entry : raw.split(",")) {
                String[] parts = entry.split(":", 3);
                if (parts.length == 3) {
                    parsed.put(parts[0], new ReviewAccount(parts[1], parts[2]));
                }
            }
        }
        this.accounts = Map.copyOf(parsed);
    }

    public Optional<ReviewAccount> find(String loginId) {
        return Optional.ofNullable(accounts.get(loginId));
    }
}
