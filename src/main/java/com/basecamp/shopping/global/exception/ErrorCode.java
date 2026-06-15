package com.basecamp.shopping.global.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    INVALID_INPUT_VALUE("AUTH_001", "입력값이 올바르지 않습니다."),

    ITEM_NOT_FOUND("ITEM_002", "상품을 찾을 수 없습니다.");

    private final String code;
    private final String message;

    ErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
