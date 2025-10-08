package ru.arkhipov.MyThirdTestApp.service;

import org.junit.jupiter.api.Test;
import ru.arkhipov.MyThirdTestApp.model.Positions;

import static org.junit.jupiter.api.Assertions.*;

class QuarterlyBonusServiceImplTest {

    @Test
    void calculate() {
        //given
        Positions position = Positions.DEV;
        double bonus = 2.0;
        int workDays = 123;
        double salary = 500.0;

        //when
        double result = new QuarterlyBonusServiceImpl().calculate(position, salary, bonus, workDays);

        //then
        double expected = 0.0;
        assertEquals(expected, result);
    }
}