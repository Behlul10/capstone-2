package models;

import java.math.BigDecimal;

public enum Cheese {
    AMERICAN("American"),
    PROVOLONE("Provolone"),
    CHEDDAR("Cheddar"),
    SWISS("Swiss");

    final BigDecimal BASE_PRICE = new BigDecimal("0.75");
    private final String name;

    Cheese(String option) {
        this.name = option;
    }
}
