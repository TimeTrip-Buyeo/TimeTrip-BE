package com.example.timetrip.domain.collection.exception;

import com.example.timetrip.global.apiPayload.exception.base.FailureException;

public class CollectionException extends FailureException {

    public CollectionException(CollectionErrorCode errorCode) {
        super(errorCode);
    }
}
