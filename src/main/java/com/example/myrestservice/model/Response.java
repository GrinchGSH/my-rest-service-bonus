package com.example.myrestservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Исходящее сообщение (response) REST-сервиса.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Response {

    /** Уникальный идентификатор сообщения. */
    private String uid;

    /** Уникальный идентификатор операции. */
    private String operationUid;

    /** Время создания сообщения. */
    private String systemTime;

    /** Код результата: "success" или "failed". */
    private String code;

    /** Код ошибки (перечисление ErrorCodes). */
    private ErrorCodes errorCode;

    /** Сообщение об ошибке (перечисление ErrorMessages). */
    private ErrorMessages errorMessage;

    /** Годовая премия, рассчитанная сервисом. */
    private Double annualBonus;

    /** Квартальная премия (только для менеджеров). */
    private Double quarterlyBonus;
}
