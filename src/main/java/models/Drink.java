package models;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Drink implements Item {
    private BigDecimal price;
    private String name;
    private ArrayList drinkOption;
    private Enum drinkSize;



    @Override
    public BigDecimal getValue() { return this.price; }

    @Override
    public String getName() { return this.name; }
}
