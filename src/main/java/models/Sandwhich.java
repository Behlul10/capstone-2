package models;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwhich implements Item {
    private BigDecimal price;
    private String name;
    private Boolean isToasted;
    private Boolean isTopping;
    private Enum breadSizes;
    private Enum breadTypes;
    private ArrayList<Topping> toppings;

    public void Sandwhich(String name, Enum breadSizes, Enum breadTypes, boolean isTopping){
        this.name = name;
        this.breadSizes = breadSizes;
        this.breadTypes = breadTypes;
        this.isTopping = isTopping;
    }

    public void toastSandwhich() {
        //toastey toast
    }
    public void addToppings(Topping topping){
        //add topping to the top
    }

    @Override
    public BigDecimal getValue() {
        return this.price;
    }

    @Override
    public String getName() {
        return this.name;
    }
}
