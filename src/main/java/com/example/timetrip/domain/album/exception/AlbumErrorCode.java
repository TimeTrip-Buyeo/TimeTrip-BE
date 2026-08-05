package com.example.timetrip.domain.album.exception;

import com.example.timetrip.global.apiPayload.code.BaseErrorCode;
import com.example.timetrip.global.apiPayload.code.ErrorReasonDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
public enum AlbumErrorCode implements BaseErrorCode {

    PHOTO_NOT_FOUND(HttpStatus.NOT_FOUND, "PHOTO_404", "사진 정보를 찾을 수 없습니다."),
    PHOTO_ACCESS_DENIED(HttpStatus.FORBIDDEN, "AUTH_403", "해당 사진에 접근 권한이 없습니다."),
    INVALID_ALBUM_LANGUAGE(HttpStatus.BAD_REQUEST, "ALBUM4001", "응답 언어가 유효하지 않습니다.");

    private final HttpStatus httpStatus;
    private final String code;
    private final String message;

    @Override
    public ErrorReasonDTO getReasonHttpStatus() {
        return ErrorReasonDTO.builder()
                .httpStatus(this.httpStatus)
                .isSuccess(false)
                .code(this.code)
                .message(this.message)
                .build();
    }
}
