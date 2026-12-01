package com.example.myrestservice.service;

import com.example.myrestservice.model.Request;

/**
 * Сервис расчёта годовой и квартальной премии.
 */
public interface AnnualBonusService {

    /** Годовая премия с учётом количества дней в году (високосный/невисокосный). */
    double calculate(Request request);

    /** Квартальная премия (только для менеджеров и управленцев). */
    double calculateQuarterlyBonus(Request request);
}
