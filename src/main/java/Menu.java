import java.awt.*;
import java.util.ArrayList;

public class Menu {
    private static ArrayList<String> sandwhiches;
    private static ArrayList<String> drinks;
    private static ArrayList<String> chips;

    public ArrayList<String> getChips(){
        return chips;
    }

    public ArrayList<String> getDrinks(){
        return drinks;
    }

    public ArrayList<String> getSandwhiches(){
        return chips;
    }

    public String searchItem(String searchWord){
        String foundItem = null;
        for (String item : chips){
            if (item.equalsIgnoreCase(searchWord)){
                foundItem = item;
            }
        }
        return foundItem;
    }


}
