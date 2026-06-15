package com.basecamp.shopping.global.base;

public record FieldErrorResponse(
        String field,
        String message
) {
    public static FieldErrorResponse from(String field, String message) {
        return new FieldErrorResponse(field, message);
    }
}
