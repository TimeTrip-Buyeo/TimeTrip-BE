package com.example.timetrip.domain.story.exception;

import com.example.timetrip.global.apiPayload.code.BaseErrorCode;
import com.example.timetrip.global.apiPayload.code.ErrorReasonDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
public enum TimeslipErrorCode implements BaseErrorCode {

    TIMESLIP_NOT_FOUND(HttpStatus.NOT_FOUND, "TIMESLIP4041", "타임슬립 정보를 찾을 수 없습니다."),
    INVALID_TIMESLIP_PHOTO(HttpStatus.BAD_REQUEST, "TIMESLIP4001", "유효하지 않은 사진 파일입니다."),
    TIMESLIP_PHOTO_URL_CREATE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "TIMESLIP5001", "타임슬립 사진 URL 생성에 실패했습니다.");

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
