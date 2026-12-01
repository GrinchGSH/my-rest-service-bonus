package com.example.myrestservice.model;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Перечисление сообщений об ошибках ответа.
 */
public enum ErrorMessages {

    NONE(""),
    UNSUPPORTED("Не поддерживаемая ошибка"),
    VALIDATION("Ошибка валидации"),
    UNKNOWN("Произошла непредвиденная ошибка");

    private final String value;

    ErrorMessages(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
