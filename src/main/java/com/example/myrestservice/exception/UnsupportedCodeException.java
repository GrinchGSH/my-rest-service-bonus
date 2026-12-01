package com.example.myrestservice.exception;

/**
 * Исключение, выбрасываемое при неподдерживаемом коде (uid == 123).
 */
public class UnsupportedCodeException extends RuntimeException {

    public UnsupportedCodeException(String message) {
        super(message);
    }
}
