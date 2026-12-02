package models;

import java.math.BigDecimal;

public class Topping {
    private ToppingOption option;

    private String name;
    private boolean isPremium;
    private BigDecimal price;
    private Enum toppingType;

    public Topping(ToppingOption option) {
        //this is a Meart toppign
        this.option = option;
        this.name = option.getName();
    }


    public String getName(){ return this.name; }

    public BigDecimal getPrice(){ return option.getPrice(); }
}
