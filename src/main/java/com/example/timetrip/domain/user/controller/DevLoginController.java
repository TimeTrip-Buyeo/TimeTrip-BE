package com.example.timetrip.domain.user.controller;

import com.example.timetrip.domain.user.dto.UserRequestDTO;
import com.example.timetrip.domain.user.dto.UserResponseDTO;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.service.command.ReviewAccountRegistry;
import com.example.timetrip.domain.user.service.command.UserCommandService;
import com.example.timetrip.global.apiPayload.ApiResponse;
import com.example.timetrip.global.exception.AuthException;
import com.example.timetrip.global.exception.SecurityErrorCode;
import com.example.timetrip.global.jwt.ReviewLoginRateLimiter;
import com.example.timetrip.global.oauth2.userinfo.DevOAuth2UserInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

// Google Play 심사 / 공모전 심사 / 내부 QA 전용 고정 계정 로그인.
// app.dev-login.enabled=true 일 때만 빈이 등록되며, app.dev-login.accounts에 설정된
// 고정 계정(아이디:비밀번호:email)만 로그인 가능하다. 임의 email로 계정을 만들 수는 없다.
@Slf4j
@Tag(name = "Review Login", description = "Google Play 심사/공모전 심사/내부 QA 전용 고정 계정 로그인 API")
@RestController
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.dev-login.enabled", havingValue = "true")
public class DevLoginController {

    // account를 못 찾았을 때도 동일한 길이의 비교 연산을 수행시켜, 응답 시간 차이로
    // 아이디 존재 여부가 새어나가는 것을 최소화하기 위한 더미 값.
    private static final String DUMMY_PASSWORD = "dummy-password-for-constant-time-compare";

    // 등록되지 않은 loginId는 공격자가 임의로 지정한 값 그대로 rate limit 키를 만들면
    // Redis에 키가 무제한으로 쌓일 수 있어, 존재하지 않는 아이디는 이 공용 버킷 하나로 묶는다.
    private static final String UNKNOWN_ACCOUNT_BUCKET = "__unknown__";

    private final UserCommandService userCommandService;
    private final ReviewAccountRegistry reviewAccountRegistry;
    private final ReviewLoginRateLimiter reviewLoginRateLimiter;

    @PostConstruct
    void warnIfEnabled() {
        log.warn("[SECURITY] DevLoginController가 활성화되었습니다 (app.dev-login.enabled=true). "
                + "POST /users/dev 로 app.dev-login.accounts에 설정된 고정 계정만 로그인 가능합니다 "
                + "(아이디/비밀번호 검증 + 아이디별 실패 시도 rate limit 적용).");
    }

    @Operation(summary = "리뷰어 로그인", description = "app.dev-login.accounts에 사전 등록된 고정 계정(아이디/비밀번호)으로만 로그인하고 accessToken/refreshToken을 발급합니다.")
    @PostMapping("/users/dev")
    public ApiResponse<UserResponseDTO.LoginResponse> loginWithDev(
            @RequestBody(required = false) UserRequestDTO.DevLoginRequest request) {
        String loginId = request == null ? null : request.loginId();
        String password = request == null ? null : request.password();

        if (!StringUtils.hasText(loginId) || password == null) {
            throw new AuthException(SecurityErrorCode.INVALID_REVIEW_LOGIN_CREDENTIALS);
        }

        ReviewAccountRegistry.ReviewAccount account = reviewAccountRegistry.find(loginId).orElse(null);
        // rate limit 키는 loginId를 그대로 쓰지 않고, 등록된 계정일 때만 loginId를 쓰고
        // 그 외에는 공용 버킷으로 묶어서 Redis 키 공간을 설정된 계정 수 + 1로 제한한다.
        String rateLimitKey = account != null ? loginId : UNKNOWN_ACCOUNT_BUCKET;

        if (reviewLoginRateLimiter.isBlocked(rateLimitKey)) {
            throw new AuthException(SecurityErrorCode.REVIEW_LOGIN_TOO_MANY_ATTEMPTS);
        }

        String expectedPassword = account != null ? account.password() : DUMMY_PASSWORD;

        boolean passwordMatches = MessageDigest.isEqual(
                expectedPassword.getBytes(StandardCharsets.UTF_8),
                password.getBytes(StandardCharsets.UTF_8)
        );

        if (account == null || !passwordMatches) {
            reviewLoginRateLimiter.recordFailure(rateLimitKey);
            throw new AuthException(SecurityErrorCode.INVALID_REVIEW_LOGIN_CREDENTIALS);
        }

        reviewLoginRateLimiter.reset(rateLimitKey);
        DevOAuth2UserInfo userInfo = new DevOAuth2UserInfo(account.email());
        return ApiResponse.onSuccess(userCommandService.login(userInfo, User.Provider.DEV));
    }
}
