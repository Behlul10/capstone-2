import java.util.ArrayList;

public class Cart {
    ArrayList<Item> items;

    public void addItem(Item item){ items.add(item); }

    public void removeItem(Item item){ items.remove(item); }
}
