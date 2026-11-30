package models;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Cart {
    ArrayList<Item> items;

    public void addItem(Item item){ items.add(item); }

    public void removeItem(Item item){ items.remove(item); }

    public BigDecimal CalculateTotalCost() {
        return null;
    }
}
