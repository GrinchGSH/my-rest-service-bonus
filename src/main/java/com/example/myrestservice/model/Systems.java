package com.example.myrestservice.model;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Перечисление систем-отправителей.
 */
public enum Systems {

    ERP("Enterprise Resource Planning"),
    CRM("Customer Relationship Management"),
    WMS("Warehouse Management System");

    private final String description;

    Systems(String description) {
        this.description = description;
    }

    @JsonCreator
    public static Systems fromValue(String value) {
        if (value == null) {
            return null;
        }
        for (Systems s : values()) {
            if (s.name().equalsIgnoreCase(value)) {
                return s;
            }
        }
        return null;
    }

    public String getDescription() {
        return description;
    }
}
