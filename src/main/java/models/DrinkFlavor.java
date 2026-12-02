package models;

import java.math.BigDecimal;

public enum DrinkFlavor implements ToppingOption {
    ARABCOLA("Arab-Cola"),
    GAZOZ("Gazoz"),
    AYRAN("Ayran"),
    SALEP("Salep"),
    HOTCOCOA("Hot-Chocolate");

    final BigDecimal BASE_PRICE = new BigDecimal("2.00");
    private final String name;

    DrinkFlavor(String option) {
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
