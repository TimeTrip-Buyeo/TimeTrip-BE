package com.example.timetrip.domain.user.dto;

public class UserRequestDTO {

    public record ReissueRequest(
            String accessToken,
            String refreshToken
    ) {
    }

    public record SocialLoginRequest(
            String accessToken
    ) {
    }

    // 구글 로그인 전용. 앱은 idToken의 aud가 항상 GoogleSignin.configure({webClientId})로 고정되므로
    // accessToken 대신 idToken을 받는다 (accessToken은 서명 SHA-1로 자동 매칭되는 Android 클라이언트 기준이라 불안정함).
    public record GoogleLoginRequest(
            String idToken
    ) {
    }

    // 리뷰/심사용 고정 계정 로그인 전용. loginId/password는 app.dev-login.accounts에 설정된 고정 계정만 통과한다.
    public record DevLoginRequest(
            String loginId,
            String password
    ) {
    }
}
