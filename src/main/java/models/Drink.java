package models;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Drink implements Item {
    private BigDecimal price;
    private DrinkOption drinkOption;
    private DrinkSize drinkSize;

    public Drink(DrinkOption flavor, DrinkSize size){
        this.drinkSize = size;
        this.drinkOption = flavor;
        this.price = size.getPrice();
    }

    @Override
    public BigDecimal getValue() { return this.price; }

    @Override
    public String getName() { return this.drinkOption.getName(); }
}
