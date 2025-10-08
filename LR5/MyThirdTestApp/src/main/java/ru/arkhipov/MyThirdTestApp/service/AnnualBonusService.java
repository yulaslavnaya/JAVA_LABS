package ru.arkhipov.MyThirdTestApp.service;

import org.springframework.stereotype.Service;
import ru.arkhipov.MyThirdTestApp.model.Positions;
import ru.arkhipov.MyThirdTestApp.model.Response;

@Service
public interface AnnualBonusService {
    double calculate(Positions positions, double salary, double bonus, int workDays);
}
