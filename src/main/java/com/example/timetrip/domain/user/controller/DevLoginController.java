package com.example.timetrip.domain.user.controller;

import com.example.timetrip.domain.user.dto.UserRequestDTO;
import com.example.timetrip.domain.user.dto.UserResponseDTO;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.service.command.UserCommandService;
import com.example.timetrip.global.apiPayload.ApiResponse;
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

// 개발 환경 전용 로그인. app.dev-login.enabled=true 일 때만 빈이 등록되며, 운영 환경에서는 기본값(false)으로 아예 존재하지 않는다.
@Slf4j
@Tag(name = "Dev", description = "개발 환경 전용 API")
@RestController
@RequiredArgsConstructor
@ConditionalOnProperty(name = "app.dev-login.enabled", havingValue = "true")
public class DevLoginController {

    private static final String DEFAULT_DEV_EMAIL = "dev@timetrip.local";

    private final UserCommandService userCommandService;

    @PostConstruct
    void warnIfEnabled() {
        log.warn("[SECURITY] DevLoginController가 활성화되었습니다 (app.dev-login.enabled=true). "
                + "POST /users/dev 로 인증 없이 회원 생성이 가능합니다. 운영 환경이라면 즉시 DEV_LOGIN_ENABLED를 비활성화하세요.");
    }

    @Operation(summary = "개발용 로그인", description = "실제 소셜 로그인 없이 email로 테스트 회원을 조회/생성하고 accessToken/refreshToken을 발급합니다. 개발 환경에서만 동작합니다.")
    @PostMapping("/users/dev")
    public ApiResponse<UserResponseDTO.LoginResponse> loginWithDev(
            @RequestBody(required = false) UserRequestDTO.DevLoginRequest request) {
        String email = (request != null && StringUtils.hasText(request.email()))
                ? request.email()
                : DEFAULT_DEV_EMAIL;
        DevOAuth2UserInfo userInfo = new DevOAuth2UserInfo(email);
        return ApiResponse.onSuccess(userCommandService.login(userInfo, User.Provider.DEV));
    }
}
