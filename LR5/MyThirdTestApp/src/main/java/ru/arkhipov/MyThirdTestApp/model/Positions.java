package ru.arkhipov.MyThirdTestApp.model;

import lombok.Getter;

@Getter
public enum Positions {
    DEV(2.2, false),
    HR(1.2, false),
    TL(2.6, true),
    PM(2.8, true),
    QA(1.8, false),
    CEO(3.5, true);
    private final double positionsCoefficient;
    private final boolean isManager;

    Positions(double positionsCoefficient, boolean isManager) {
        this.positionsCoefficient = positionsCoefficient;
        this.isManager = isManager;
    }

    public boolean getIsManager() {
        return isManager;
    }

}
