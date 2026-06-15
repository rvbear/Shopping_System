package com.basecamp.shopping.global.exception;

import com.basecamp.shopping.global.base.FailResponse;
import com.basecamp.shopping.global.base.FieldErrorResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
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
                .status(HttpStatus.BAD_REQUEST)
                .body(
                        FailResponse.fail(ErrorCode.INVALID_INPUT_VALUE, errors)
                );
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<FailResponse> handleEntityNotFoundException(EntityNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(
                        FailResponse.fail(ErrorCode.ITEM_NOT_FOUND)
                );
    }
}
