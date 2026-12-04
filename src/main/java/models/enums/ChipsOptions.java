package models.enums;

import models.ToppingOption;

import java.math.BigDecimal;

public enum ChipsOptions implements ToppingOption {
    DRIEDFRUIT("Dried Fruit"),
    POTATO("Home Made Fried Potato Chips");

    final BigDecimal BASE_PRICE = new BigDecimal("1.50");
    private final String name;

    ChipsOptions(String option) {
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
