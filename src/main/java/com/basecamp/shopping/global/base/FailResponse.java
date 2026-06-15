package com.basecamp.shopping.global.base;

import com.basecamp.shopping.global.exception.ErrorCode;

import java.time.LocalDateTime;
import java.util.List;

public record FailResponse(
        boolean success,
        String code,
        String message,
        LocalDateTime timestamp,
        List<FieldErrorResponse> errors
){
    public static FailResponse fail(ErrorCode data, List<FieldErrorResponse> errors) {
        return new FailResponse(
                false,
                data.getCode(),
                data.getMessage(),
                LocalDateTime.now(),
                errors
        );
    }

    public static FailResponse fail(ErrorCode errorCode) {
        return new FailResponse(
                false,
                errorCode.getCode(),
                errorCode.getMessage(),
                LocalDateTime.now(),
                List.of()
        );
    }
}
