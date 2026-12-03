package models;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Sandwhich implements Item {
    private BigDecimal price;
    private Boolean isToasted;
    private final BreadSize breadSize;
    private final Bread breadTypes;
    private ArrayList<Topping> toppings;

    public Sandwhich(BreadSize breadSize, Bread breadTypes, boolean isToasted, ArrayList<Topping> toppingOptions){
        this.breadSize  = breadSize;
        this.breadTypes = breadTypes;
        this.toppings = toppingOptions;
        this.isToasted = isToasted;
        this.price = breadSize.getPrice();
        for (Topping item : toppingOptions){
            this.price = this.price.add(item.getPrice());
        }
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
        if(this.isToasted){
            return "Toasted " + this.breadSize.getSize() + " " + this.breadTypes.getName() + " Sandwich";
        } else {
            return this.breadSize.getSize() + " " + this.breadTypes.getName() + " Sandwich";
        }
    }
}
