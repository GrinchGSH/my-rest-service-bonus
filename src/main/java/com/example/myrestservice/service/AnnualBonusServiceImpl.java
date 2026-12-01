package com.example.myrestservice.service;

import com.example.myrestservice.model.Request;

import org.springframework.stereotype.Service;

/**
 * Реализация сервиса расчёта премии.
 */
@Service
public class AnnualBonusServiceImpl implements AnnualBonusService {

    @Override
    public double calculate(Request request) {
        int daysInYear = isLeapYear(request.getYear()) ? 366 : 365;
        double rate = request.getPosition().getBonusPercent() / 100.0;
        return request.getSalary() * rate * (daysInYear / 365.0);
    }

    @Override
    public double calculateQuarterlyBonus(Request request) {
        if (!request.getPosition().isManager()) {
            throw new IllegalArgumentException(
                    "Квартальная премия доступна только менеджерам и управленцам");
        }
        return calculate(request) / 4.0;
    }

    private boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
}
