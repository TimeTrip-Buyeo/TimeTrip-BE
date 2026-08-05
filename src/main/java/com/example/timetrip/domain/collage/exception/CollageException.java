package com.example.timetrip.domain.collage.exception;

import com.example.timetrip.global.apiPayload.exception.base.FailureException;

public class CollageException extends FailureException {

    public CollageException(CollageErrorCode errorCode) {
        super(errorCode);
    }
}
