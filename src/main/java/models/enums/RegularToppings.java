package models.enums;

import models.ToppingOption;

import java.math.BigDecimal;

public enum RegularToppings implements ToppingOption {
    LETTUCE("Lettuce"),
    Peppers("Peppers"),
    ONIONS("Onions"),
    TOMATOES("Tomatoes"),
    JALAPENOS("Jalapenos"),
    CUCUMBERS("Cucumbers"),
    PICKLES("Pickles"),
    GUACAMOLE("Guacamole"),
    MUSHROOMS("Mushrooms");

    final BigDecimal BASE_PRICE = new BigDecimal("0");
    private final String name;

    RegularToppings(String option) {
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
