package models;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Cart {
    ArrayList<Item> items = new ArrayList<>();

    public void addItem(Item item){ items.add(item); }

    public void removeItem(Item item){ items.remove(item); }

    public BigDecimal CalculateTotalCost() {
        BigDecimal total = BigDecimal.ZERO;
        for (Item product: items){
            total = total.add(product.getValue());
        }
        return total;
    }

    public ArrayList<Item> items() {
        return items;
    }
}
