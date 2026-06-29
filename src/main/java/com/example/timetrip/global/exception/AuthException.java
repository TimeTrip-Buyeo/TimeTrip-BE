package com.example.timetrip.global.exception;

import lombok.Getter;

@Getter
public class AuthException extends RuntimeException {

    private final JwtErrorCode errorCode;

    public AuthException(JwtErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}
