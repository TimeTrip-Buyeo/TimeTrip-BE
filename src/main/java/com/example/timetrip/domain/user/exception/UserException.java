package com.example.timetrip.domain.user.exception;

import com.example.timetrip.global.apiPayload.exception.base.FailureException;

public class UserException extends FailureException {

    public UserException(UserErrorCode errorCode) {
        super(errorCode);
    }
}
