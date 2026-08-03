package com.example.timetrip.domain.collage.exception;

import com.example.timetrip.global.apiPayload.exception.base.FailureException;

public class SelfieException extends FailureException {

    public SelfieException(SelfieErrorCode errorCode) {
        super(errorCode);
    }
}
