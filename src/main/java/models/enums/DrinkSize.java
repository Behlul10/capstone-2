package models.enums;

import java.math.BigDecimal;

public enum DrinkSize {
    SMALL("Small"),
    MEDIUM("Medium"),
    LARGE("Large");

    private final String size;
    private BigDecimal price;

    DrinkSize(String size) {
        this.size = size;
        this.price = switch (this.size) {
            case "Small" -> new BigDecimal("2.00");
            case "Medium" ->  new BigDecimal("2.50");
            case "Large" ->  new BigDecimal("3.00");
            default -> throw new IllegalStateException("Unexpected value: " + this.size);
        };
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public String getName(){
        return this.size;
    }
}
