package models;

import java.math.BigDecimal;

public enum Meat {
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
}
