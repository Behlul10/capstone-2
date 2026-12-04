package models;

import models.enums.Cheese;
import models.enums.Meat;

import java.math.BigDecimal;

public class Topping {
    private ToppingOption option;
    private boolean isExtra;
    private String name;
    private static final BigDecimal EXTRA_MEAT = BigDecimal.valueOf(0.50);
    private static final BigDecimal EXTRA_CHEESE = BigDecimal.valueOf(0.30);

    public Topping(ToppingOption option) {
        this.option = option;
        this.name = option.getName();
        this.isExtra = false;
    }

    public Topping(ToppingOption option, boolean isExtra) {
        this.option = option;
        this.isExtra = isExtra;
        if (isExtra) {
            this.name = "Extra " + option.getName();
        } else {
            this.name = option.getName();
        }
    }


    public String getName(){ return this.name; }

    public BigDecimal getPrice(){
        if (isExtra){
            if (Meat.class.isInstance(this.option)){
                return this.option.getPrice().add(EXTRA_MEAT);
            } else if (Cheese.class.isInstance(this.option)) {
                return this.option.getPrice().add(EXTRA_CHEESE);
            }
        }
        return option.getPrice();
    }
}
