package models;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Drink implements Item {
    private BigDecimal price;
    private DrinkOption drinkOption;
    private DrinkSize drinkSize;
    private String name;

    public Drink(DrinkOption flavor, DrinkSize size){
        this.drinkSize = size;
        this.drinkOption = flavor;
        this.price = size.getPrice();
        this.name = size + " " + drinkOption.getName();
    }

    @Override
    public BigDecimal getValue() { return this.price; }

    @Override
    public String getName() { return this.name; }
}
