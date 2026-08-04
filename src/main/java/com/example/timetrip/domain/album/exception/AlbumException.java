package com.example.timetrip.domain.album.exception;

import com.example.timetrip.global.apiPayload.exception.GeneralException;

public class AlbumException extends GeneralException {

    public AlbumException(AlbumErrorCode errorCode) {
        super(errorCode);
    }
}
