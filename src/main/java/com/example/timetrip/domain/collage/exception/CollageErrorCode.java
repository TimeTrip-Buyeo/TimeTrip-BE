package com.example.timetrip.domain.collage.exception;

import com.example.timetrip.global.apiPayload.code.BaseErrorCode;
import com.example.timetrip.global.apiPayload.code.ErrorReasonDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
public enum CollageErrorCode implements BaseErrorCode {

    INVALID_COLLAGE_LANGUAGE(HttpStatus.BAD_REQUEST, "COLLAGE4001", "응답 언어가 유효하지 않습니다."),
    COLLAGE_PHOTO_COUNT_INVALID(HttpStatus.BAD_REQUEST, "COLLAGE4002", "콜라주 사진은 정확히 3장 선택해야 합니다."),
    COLLAGE_SELFIE_PHOTO_NOT_FOUND(HttpStatus.NOT_FOUND, "COLLAGE4041", "선택한 셀카 사진을 찾을 수 없습니다."),
    COLLAGE_SELFIE_PHOTO_ACCESS_DENIED(HttpStatus.FORBIDDEN, "COLLAGE4031", "선택한 셀카 사진에 접근 권한이 없습니다."),
    FRAME_NOT_FOUND(HttpStatus.NOT_FOUND, "COLLAGE4042", "프레임을 찾을 수 없습니다."),
    COLLAGE_NOT_FOUND(HttpStatus.NOT_FOUND, "COLLAGE4043", "콜라주를 찾을 수 없습니다."),
    COLLAGE_ACCESS_DENIED(HttpStatus.FORBIDDEN, "COLLAGE4032", "해당 콜라주에 접근 권한이 없습니다."),
    COLLAGE_IMAGE_COMPOSITION_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "COLLAGE5001", "콜라주 이미지 생성에 실패했습니다."),
    COLLAGE_PHOTO_URL_CREATE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "COLLAGE5002", "콜라주 사진 URL 생성에 실패했습니다."),
    INVALID_FRAME_IMAGE_URL(HttpStatus.BAD_REQUEST, "COLLAGE4003", "프레임 이미지 URL이 유효하지 않습니다."),
    FRAME_ADMIN_ACCESS_DENIED(HttpStatus.FORBIDDEN, "COLLAGE4033", "프레임 등록 권한이 없습니다.");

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
