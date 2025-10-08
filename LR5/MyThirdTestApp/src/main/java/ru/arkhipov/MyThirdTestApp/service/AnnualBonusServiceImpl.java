package ru.arkhipov.MyThirdTestApp.service;

import org.springframework.stereotype.Service;
import ru.arkhipov.MyThirdTestApp.model.Positions;

import java.time.LocalDate;

@Service
public class AnnualBonusServiceImpl implements AnnualBonusService {
    @Override
    public double calculate(Positions positions, double salary, double bonus, int workDays){
        return salary * bonus * daysInYear() * positions.getPositionsCoefficient() / workDays;
    }

    private static int daysInYear () {
        int currentYear = LocalDate.now().getYear();

        // Год високосный, если:
        // - делится на 4 без остатка И
        // - не делится на 100 без остатка ИЛИ делится на 400 без остатка
        if ((currentYear % 4 == 0) && (currentYear % 100 != 0 || currentYear % 400 == 0)){
            return 366;
        } else {
            return 365;
        }
    }
}
