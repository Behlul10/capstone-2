package models.enums;

import models.ToppingOption;

import java.math.BigDecimal;

public enum Cheese implements ToppingOption {
    AMERICAN("American"),
    PROVOLONE("Provolone"),
    CHEDDAR("Cheddar"),
    SWISS("Swiss");

    final BigDecimal BASE_PRICE = new BigDecimal("0.75");
    private final String name;

    Cheese(String option) {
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
