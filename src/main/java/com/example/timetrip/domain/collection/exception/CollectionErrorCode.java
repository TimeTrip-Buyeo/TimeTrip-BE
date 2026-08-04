package com.example.timetrip.domain.collection.exception;

import com.example.timetrip.global.apiPayload.code.BaseErrorCode;
import com.example.timetrip.global.apiPayload.code.ErrorReasonDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
public enum CollectionErrorCode implements BaseErrorCode {

    COLLECTION_ITEM_NOT_FOUND(HttpStatus.NOT_FOUND, "COLLECTION4041", "해당 컬렉션 아이템을 찾을 수 없습니다."),
    COLLECTION_ITEM_POSE_NOT_FOUND(HttpStatus.NOT_FOUND, "COLLECTION4042", "해당 컬렉션 아이템 포즈를 찾을 수 없습니다."),
    INVALID_COLLECTION_ITEM_TYPE(HttpStatus.BAD_REQUEST, "COLLECTION4001", "컬렉션 아이템 타입이 유효하지 않습니다."),
    INVALID_COLLECTION_LANGUAGE(HttpStatus.BAD_REQUEST, "COLLECTION4002", "응답 언어가 유효하지 않습니다.");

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
