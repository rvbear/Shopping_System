package com.basecamp.shopping.global.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
    // Common
    VALID_NOT_FOUND("AUTH_001", "정보를 찾을 수 없습니다."),
    INVALID_INPUT_VALUE("AUTH_002", "입력값이 올바르지 않습니다."),

    // Item
    ITEM_NOT_FOUND("ITEM_001", "상품을 찾을 수 없습니다."),
    OUT_OF_STOCK("ITEM_002", "상품의 재고가 부족합니다."),

    // Order
    ORDER_NOT_FOUND("ORDER_001", "주문을 찾을 수 없습니다."),
    INVALID_AMOUNT_VALUE("ORDER_002", "주문 금액이 올바르지 않습니다.");

    private final String code;
    private final String message;

    ErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
