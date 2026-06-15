package com.basecamp.shopping.global.base;

public record SuccessResponse<T>(
        boolean success,
        String code,
        String message,
        T data
) {
    public static <T> SuccessResponse<T> success(T data) {
        return new SuccessResponse<>(true, "SUCCESS", "요청이 성공했습니다.", data);
    }
}
