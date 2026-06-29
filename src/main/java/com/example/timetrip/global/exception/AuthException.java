package com.example.timetrip.global.exception;

import com.example.timetrip.global.apiPayload.exception.base.FailureException;

public class AuthException extends FailureException {

    public AuthException(SecurityErrorCode errorCode) {
        super(errorCode);
    }
}
