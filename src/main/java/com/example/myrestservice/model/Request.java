package com.example.myrestservice.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;

/**
 * Входящее сообщение (request) REST-сервиса.
 */
@Data
public class Request {

    /** Уникальный идентификатор сообщения (обязательное, до 32 символов). */
    @NotBlank(message = "uid не должен быть пустым")
    @Size(max = 32, message = "uid не длиннее 32 символов")
    private String uid;

    /** Уникальный идентификатор операции (обязательное, до 32 символов). */
    @NotBlank(message = "operationUid не должен быть пустым")
    @Size(max = 32, message = "operationUid не длиннее 32 символов")
    private String operationUid;

    /** Имя системы отправителя (перечисление Systems). */
    private Systems systemName;

    /** Время создания сообщения (обязательное). */
    @NotBlank(message = "systemTime не должен быть пустым")
    private String systemTime;

    /** Наименование ресурса (необязательное). */
    private String source;

    /** Уникальный идентификатор коммуникации (обязательное, 1..100000). */
    @Min(value = 1, message = "communicationId должен быть не меньше 1")
    @Max(value = 100000, message = "communicationId должен быть не больше 100000")
    private int communicationId;

    /** Уникальный идентификатор шаблона (необязательное). */
    private Integer templateId;

    /** Код продукта (необязательное). */
    private Integer productCode;

    /** Смс-код (необязательное). */
    private Integer smsCode;

    /** Годовая заработная плата сотрудника. */
    private double salary;

    /** Должность сотрудника (перечисление Positions). */
    private Positions position;

    /** Год, для которого рассчитывается премия. */
    private int year;
}
