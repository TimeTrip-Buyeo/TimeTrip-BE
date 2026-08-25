package com.example.timetrip.domain.user.exception;

import com.example.timetrip.global.apiPayload.code.BaseErrorCode;
import com.example.timetrip.global.apiPayload.code.ErrorReasonDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
public enum UserErrorCode implements BaseErrorCode {

    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USER404_1", "사용자 정보가 존재하지 않습니다."),
    WITHDRAWAL_GRACE_PERIOD_EXPIRED(HttpStatus.FORBIDDEN, "USER403_1", "탈퇴 후 재가입 유예기간이 지나 계정을 복구할 수 없습니다.");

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
