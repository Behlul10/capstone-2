package models;

import java.math.BigDecimal;

public enum Sauce {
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
}
