package models;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Chips implements Item {
    private String nameOption;
    private final static BigDecimal PRICE = new BigDecimal("3");
    private final static ArrayList chipsOptions = null;


    @Override
    public BigDecimal getValue() { return PRICE; }

    @Override
    public String getName() { return this.nameOption; }
}
