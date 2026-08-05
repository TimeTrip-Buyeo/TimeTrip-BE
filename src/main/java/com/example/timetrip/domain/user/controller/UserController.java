package com.example.timetrip.domain.user.controller;

import com.example.timetrip.domain.user.annotation.CurrentUser;
import com.example.timetrip.domain.user.converter.UserConverter;
import com.example.timetrip.domain.user.dto.UserRequestDTO;
import com.example.timetrip.domain.user.dto.UserResponseDTO;
import com.example.timetrip.domain.user.entity.User;
import com.example.timetrip.domain.user.service.command.UserCommandService;
import com.example.timetrip.global.apiPayload.ApiResponse;
import com.example.timetrip.global.apiPayload.code.base.SuccessCode;
import com.example.timetrip.global.oauth2.SocialLoginClient;
import com.example.timetrip.global.oauth2.userinfo.OAuth2UserInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@Tag(name = "User", description = "사용자 관련 API")
@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserCommandService userCommandService;
    private final SocialLoginClient socialLoginClient;

    @Operation(summary = "카카오 로그인", description = "카카오 SDK로 발급받은 accessToken을 검증하고 accessToken/refreshToken을 발급합니다.")
    @PostMapping("/users/kakao")
    public ApiResponse<UserResponseDTO.LoginResponse> loginWithKakao(
            @RequestBody UserRequestDTO.SocialLoginRequest request) {
        OAuth2UserInfo userInfo = socialLoginClient.fetchUserInfo(User.Provider.KAKAO, request.accessToken());
        return ApiResponse.onSuccess(userCommandService.login(userInfo, User.Provider.KAKAO));
    }

    @Operation(summary = "구글 로그인", description = "구글 SDK로 발급받은 accessToken을 검증하고 accessToken/refreshToken을 발급합니다.")
    @PostMapping("/users/google")
    public ApiResponse<UserResponseDTO.LoginResponse> loginWithGoogle(
            @RequestBody UserRequestDTO.SocialLoginRequest request) {
        OAuth2UserInfo userInfo = socialLoginClient.fetchUserInfo(User.Provider.GOOGLE, request.accessToken());
        return ApiResponse.onSuccess(userCommandService.login(userInfo, User.Provider.GOOGLE));
    }

    @Operation(summary = "토큰 재발급", description = "Refresh-Token 헤더의 refreshToken으로 새로운 accessToken과 refreshToken을 발급받습니다.")
    @Parameter(name = "Refresh-Token", description = "리프레시 토큰", required = true)
    @PostMapping("/auth/token/reissue")
    public ApiResponse<UserResponseDTO.LoginResponse> reissue(
            @RequestHeader("Refresh-Token") String refreshToken) {
        return ApiResponse.onSuccess(userCommandService.reissue(refreshToken));
    }

    @Operation(summary = "로그아웃", description = "Access Token을 블랙리스트에 등록하고 Refresh Token을 삭제합니다.",
            security = @SecurityRequirement(name = "bearerAuth"))
    @PostMapping("/auth/logout")
    public ApiResponse<Void> logout(@CurrentUser User user, HttpServletRequest request) {
        String accessToken = resolveToken(request);
        userCommandService.logout(user.getId(), accessToken);
        return ApiResponse.of(SuccessCode._NO_CONTENT, null);
    }

    @Operation(summary = "내 정보 조회", description = "accessToken을 통해 로그인한 사용자 정보를 조회합니다.",
            security = @SecurityRequirement(name = "bearerAuth"))
    @GetMapping("/users")
    public ApiResponse<UserResponseDTO.UserInfoResponse> getMyInfo(@CurrentUser User user) {
        return ApiResponse.onSuccess(UserConverter.toUserInfoResponse(user));
    }

    @Operation(summary = "회원 탈퇴", description = "계정을 소프트 삭제(deletedAt 기록)하고 토큰을 무효화합니다.",
            security = @SecurityRequirement(name = "bearerAuth"))
    @DeleteMapping("/users")
    public ApiResponse<Void> withdraw(@CurrentUser User user, HttpServletRequest request) {
        String accessToken = resolveToken(request);
        userCommandService.withdraw(user.getId(), accessToken);
        return ApiResponse.of(SuccessCode._NO_CONTENT, null);
    }

    private String resolveToken(HttpServletRequest request) {
        String bearer = request.getHeader("Authorization");
        if (StringUtils.hasText(bearer) && bearer.startsWith("Bearer ")) {
            return bearer.substring(7);
        }
        return null;
    }
}
