package models;

import java.math.BigDecimal;

public class Topping {
    private String name;
    private boolean isPremium;
    private BigDecimal price;
    private Enum toppingType;


    public String getName(){ return this.name; }

    public BigDecimal getPrice(){ return this.price; }
}
