package com.example.myrestservice.service;

import com.example.myrestservice.model.Positions;
import com.example.myrestservice.model.Request;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit-тесты сервиса расчёта премии.
 */
class AnnualBonusServiceImplTest {

    private final AnnualBonusServiceImpl service = new AnnualBonusServiceImpl();

    private Request request(Positions position, double salary, int year) {
        Request r = new Request();
        r.setPosition(position);
        r.setSalary(salary);
        r.setYear(year);
        return r;
    }

    @Test
    void calculateForDeveloperInNonLeapYear() {
        Request r = request(Positions.DEV, 100000, 2023);
        assertEquals(10000.0, service.calculate(r), 0.001);
    }

    @Test
    void calculateForDeveloperInLeapYear() {
        Request r = request(Positions.DEV, 100000, 2024);
        assertEquals(10000.0 * 366 / 365, service.calculate(r), 0.001);
    }

    @Test
    void calculateForManager() {
        Request r = request(Positions.TL, 100000, 2023);
        assertEquals(15000.0, service.calculate(r), 0.001);
    }

    @Test
    void quarterlyBonusForManager() {
        Request r = request(Positions.TL, 100000, 2023);
        assertEquals(15000.0 / 4, service.calculateQuarterlyBonus(r), 0.001);
    }

    @Test
    void quarterlyBonusForNonManagerThrows() {
        Request r = request(Positions.DEV, 100000, 2023);
        assertThrows(IllegalArgumentException.class, () -> service.calculateQuarterlyBonus(r));
    }
}
