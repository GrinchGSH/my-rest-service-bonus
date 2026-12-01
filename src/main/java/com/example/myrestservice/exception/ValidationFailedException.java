package com.example.myrestservice.exception;

/**
 * Исключение при ошибке валидации бизнес-правил.
 */
public class ValidationFailedException extends RuntimeException {

    public ValidationFailedException(String message) {
        super(message);
    }
}
