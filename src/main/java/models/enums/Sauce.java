package models.enums;

import models.ToppingOption;

import java.math.BigDecimal;

public enum Sauce implements ToppingOption {
    MAYO("mayo"),
    MUSTARD("mustard"),
    KETCHUP("ketchup"),
    ITALIAN("italian"),
    THOUSAND("thousand"),
    VINAIGRETTE("vinaigrette");

    final BigDecimal BASE_PRICE = new BigDecimal("0");
    private final String name;

    Sauce(String option) {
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
