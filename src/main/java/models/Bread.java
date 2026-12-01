package models;

import java.math.BigDecimal;

public enum Bread {
    WHITE("White"),
    WHEAT("Wheat"),
    RYE("RYE"),
    WRAP("Wrap");

    final BigDecimal BASE_PRICE = new BigDecimal("5.5");
    private final String name;

    Bread(String option) {
        this.name = option;
    }
}
