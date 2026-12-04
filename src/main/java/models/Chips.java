package models;

import models.enums.ChipsOptions;

import java.math.BigDecimal;

public class Chips implements Item {
    private String nameOption;
    private ChipsOptions chipsOptions = null;
    private BigDecimal price;

    public Chips(ChipsOptions options){
        this.chipsOptions = options;
        this.nameOption = options.getName();
        this.price = options.getPrice();
    }

    @Override
    public BigDecimal getValue() { return this.price; }

    @Override
    public String getName() { return this.nameOption; }
}
