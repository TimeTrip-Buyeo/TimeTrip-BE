package com.example.timetrip.global.exception;

import com.example.timetrip.global.apiPayload.code.BaseErrorCode;
import com.example.timetrip.global.apiPayload.code.ErrorReasonDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
public enum SecurityErrorCode implements BaseErrorCode {

    BLACKLISTED_TOKEN(HttpStatus.BAD_REQUEST, "SEC400_1", "블랙리스트로 등록된 토큰입니다."),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "SEC401_0", "인증 자격 증명이 제공되지 않았거나 유효하지 않습니다."),
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "SEC401_1", "유효하지 않은 토큰입니다."),
    EXPIRED_TOKEN(HttpStatus.UNAUTHORIZED, "SEC401_2", "만료된 토큰입니다."),
    UNSUPPORTED_TOKEN(HttpStatus.UNAUTHORIZED, "SEC401_3", "지원하지 않는 토큰입니다."),
    REFRESH_TOKEN_NOT_FOUND(HttpStatus.NOT_FOUND, "SEC404_0", "리프레시 토큰이 존재하지 않습니다."),
    REFRESH_TOKEN_MISMATCH(HttpStatus.NOT_FOUND, "SEC404_1", "리프레시 토큰이 일치하지 않습니다."),
    INVALID_SOCIAL_TOKEN(HttpStatus.UNAUTHORIZED, "SEC401_4", "유효하지 않은 소셜 로그인 토큰입니다."),
    INVALID_REVIEW_LOGIN_CREDENTIALS(HttpStatus.UNAUTHORIZED, "SEC401_5", "아이디 또는 비밀번호가 올바르지 않습니다."),
    REVIEW_LOGIN_TOO_MANY_ATTEMPTS(HttpStatus.TOO_MANY_REQUESTS, "SEC429_0", "로그인 시도가 너무 많습니다. 잠시 후 다시 시도해주세요.");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

    @Override
    public ErrorReasonDTO getReasonHttpStatus() {
        return ErrorReasonDTO.builder()
                .httpStatus(this.httpStatus)
                .isSuccess(false)
                .code(this.code)
                .message(this.message)
                .build();
    }
}
