package models;

import models.enums.DrinkOption;
import models.enums.DrinkSize;

import java.math.BigDecimal;

public class Drink implements Item {
    private BigDecimal price;
    private DrinkOption drinkOption;
    private DrinkSize drinkSize;
    private String name;

    public Drink(DrinkOption flavor, DrinkSize size){
        this.drinkSize = size;
        this.drinkOption = flavor;
        this.price = size.getPrice();
        this.name = size.getName() + " " + drinkOption.getName();
    }

    @Override
    public BigDecimal getValue() { return this.price; }

    @Override
    public String getName() { return this.name; }
}
