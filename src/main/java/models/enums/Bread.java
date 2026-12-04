package models.enums;

import models.ToppingOption;

import java.math.BigDecimal;

public enum Bread implements ToppingOption {
    WHITE("White"),
    WHEAT("Wheat"),
    RYE("RYE"),
    WRAP("Wrap");

    final BigDecimal BASE_PRICE = new BigDecimal("5.5");
    private final String name;

    Bread(String option) {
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
