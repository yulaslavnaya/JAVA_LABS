package ru.arkhipov.MyThirdTestApp.service;

import org.junit.jupiter.api.Test;
import ru.arkhipov.MyThirdTestApp.model.Positions;

import static org.junit.jupiter.api.Assertions.*;

class AnnualBonusServiceImplTest {

    @Test
    void calculate() {

        //given
        Positions position = Positions.DEV;
        double bonus = 2.0;
        int workDays = 123;
        double salary = 500.0;

        //when
        double result = new AnnualBonusServiceImpl().calculate(position, salary, bonus, workDays);

        //then
        double expected = 6528.455284552846;
        assertEquals(expected, result);
    }
}