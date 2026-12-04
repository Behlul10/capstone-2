package models;

import models.enums.Bread;
import models.enums.BreadSize;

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
            this.price = this.price.add(item.getPrice().multiply(BigDecimal.valueOf(breadSize.getMultiplier())));
        }
    }

    @Override
    public BigDecimal getValue() {
        return this.price;
    }

    @Override
    public String getName() {
        StringBuilder name = new StringBuilder();
        if (!this.toppings.isEmpty()){
            name.append(" with");
        }
        for (Topping item : this.toppings) {
            name.append(" ").append(item.getName());
        }
        if(this.isToasted){
            return "Toasted " + this.breadSize.getSize() + " inch " + this.breadTypes.getName() + " Sandwich" + name;
        } else {
            return this.breadSize.getSize() + " inch " + this.breadTypes.getName() + " Sandwich" + name;
        }
    }
}
