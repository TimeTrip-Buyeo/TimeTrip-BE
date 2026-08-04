package com.example.timetrip.domain.story.exception;

import com.example.timetrip.global.apiPayload.exception.base.FailureException;

public class StoryException extends FailureException {

    public StoryException(StoryErrorCode errorCode) {
        super(errorCode);
    }
}
