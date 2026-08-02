package com.example.timetrip.domain.spot.exception;

import com.example.timetrip.global.apiPayload.exception.base.FailureException;

public class SpotException extends FailureException {

    public SpotException(SpotErrorCode errorCode) {
        super(errorCode);
    }
}
