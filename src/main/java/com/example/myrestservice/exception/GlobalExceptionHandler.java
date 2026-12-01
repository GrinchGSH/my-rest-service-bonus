package com.example.myrestservice.exception;

import com.example.myrestservice.model.ErrorCodes;
import com.example.myrestservice.model.ErrorMessages;
import com.example.myrestservice.model.Response;

import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Единая обработка исключений REST-сервиса.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Response handleValidation(MethodArgumentNotValidException e) {
        log.error("Ошибка валидации: {}", e.getBindingResult().getAllErrors());
        return Response.builder()
                .code("failed")
                .errorCode(ErrorCodes.VALIDATION_EXCEPTION)
                .errorMessage(ErrorMessages.VALIDATION)
                .build();
    }

    @ExceptionHandler(ValidationFailedException.class)
    public Response handleValidationFailed(ValidationFailedException e) {
        log.error("ValidationFailedException: {}", e.getMessage());
        return Response.builder()
                .code("failed")
                .errorCode(ErrorCodes.VALIDATION_EXCEPTION)
                .errorMessage(ErrorMessages.VALIDATION)
                .build();
    }

    @ExceptionHandler(UnsupportedCodeException.class)
    public Response handleUnsupported(UnsupportedCodeException e) {
        log.error("UnsupportedCodeException: {}", e.getMessage());
        return Response.builder()
                .code("failed")
                .errorCode(ErrorCodes.UNSUPPORTED_CODE_EXCEPTION)
                .errorMessage(ErrorMessages.UNSUPPORTED)
                .build();
    }

    @ExceptionHandler(Exception.class)
    public Response handleUnknown(Exception e) {
        log.error("Непредвиденная ошибка: {}", e.getMessage(), e);
        return Response.builder()
                .code("failed")
                .errorCode(ErrorCodes.UNKNOWN_EXCEPTION)
                .errorMessage(ErrorMessages.UNKNOWN)
                .build();
    }
}
