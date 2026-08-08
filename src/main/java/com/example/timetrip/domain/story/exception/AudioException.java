package com.example.timetrip.domain.story.exception;

import com.example.timetrip.global.apiPayload.exception.base.FailureException;

public class AudioException extends FailureException {

    public AudioException(AudioErrorCode errorCode) {
        super(errorCode);
    }
}
