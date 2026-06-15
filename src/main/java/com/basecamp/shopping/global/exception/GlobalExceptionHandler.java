package com.basecamp.shopping.global.exception;

import com.basecamp.shopping.global.base.FailResponse;
import com.basecamp.shopping.global.base.FieldErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<FailResponse> handleValidationException(MethodArgumentNotValidException e) {
        List<FieldErrorResponse> errors = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> FieldErrorResponse.from(
                        error.getField(),
                        error.getDefaultMessage())
                )
                .toList();

        return ResponseEntity
                .badRequest()
                .body(
                        FailResponse.fail(ErrorCode.INVALID_INPUT_VALUE, errors)
                );
    }
}
