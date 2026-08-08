package com.example.timetrip.domain.story.exception;

import com.example.timetrip.global.apiPayload.exception.base.FailureException;

public class TimeslipException extends FailureException {

    public TimeslipException(TimeslipErrorCode errorCode) {
        super(errorCode);
    }
}
