package ru.arkhipov.MyThirdTestApp.service;

import org.springframework.stereotype.Service;
import ru.arkhipov.MyThirdTestApp.model.Positions;

@Service
public interface QuarterlyBonusService {
    double calculate(Positions positions, double salary, double bonus, int workDays);
}
