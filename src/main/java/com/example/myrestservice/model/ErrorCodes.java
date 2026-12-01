package com.example.myrestservice.model;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Перечисление кодов ошибок ответа.
 */
public enum ErrorCodes {

    NONE(""),
    UNSUPPORTED_CODE_EXCEPTION("UnsupportedCodeException"),
    VALIDATION_EXCEPTION("ValidationException"),
    UNKNOWN_EXCEPTION("UnknownException");

    private final String value;

    ErrorCodes(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
