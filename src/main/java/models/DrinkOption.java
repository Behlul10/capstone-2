package models;

import java.math.BigDecimal;

public enum DrinkOption {
    ARABCOLA("Arab-Cola"),
    GAZOZ("Gazoz"),
    AYRAN("Ayran"),
    SALEP("Salep"),
    HOTCOCOA("Hot-Chocolate");

    private final String name;

    DrinkOption(String option) {
        this.name = option;
    }

    public String getName() {
        return this.name;
    }
}
