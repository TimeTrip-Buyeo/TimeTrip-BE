package com.example.timetrip.domain.spotAdmin.exception;

import com.example.timetrip.global.apiPayload.exception.base.FailureException;

public class SpotAdminException extends FailureException {

    public SpotAdminException(SpotAdminErrorCode errorCode) {
        super(errorCode);
    }
}
