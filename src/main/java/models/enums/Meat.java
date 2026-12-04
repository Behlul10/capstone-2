package models.enums;

import models.ToppingOption;

import java.math.BigDecimal;

public enum Meat implements ToppingOption {
    STEAK("Steak"),
    HAM("Ham"),
    SALAMI("Salami"),
    ROASTBEEF("Roast-Beef"),
    CHICKEN("Chicken"),
    TURKEYBACON("Turkey-Bacon");

    final BigDecimal BASE_PRICE = new BigDecimal("1.00");
    private final String name;

    Meat(String option) {
        this.name = option;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public BigDecimal getPrice() {
        return BASE_PRICE;
    }
}
