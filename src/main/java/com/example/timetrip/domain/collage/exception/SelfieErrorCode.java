package com.example.timetrip.domain.collage.exception;

import com.example.timetrip.global.apiPayload.code.BaseErrorCode;
import com.example.timetrip.global.apiPayload.code.ErrorReasonDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
public enum SelfieErrorCode implements BaseErrorCode {

    INVALID_IMAGE_FILE(HttpStatus.BAD_REQUEST, "SELFIE4001", "이미지 파일이 유효하지 않습니다."),
    SELFIE_PHOTO_NOT_FOUND(HttpStatus.NOT_FOUND, "SELFIE4041", "셀카 사진을 찾을 수 없습니다."),
    SELFIE_FILE_SAVE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "SELFIE5001", "셀카 사진 저장에 실패했습니다."),
    SELFIE_PHOTO_URL_CREATE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "SELFIE5002", "셀카 사진 URL 생성에 실패했습니다.");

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
