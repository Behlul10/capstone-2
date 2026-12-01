package ui;

import java.util.ArrayList;
import java.util.Scanner;

public class DisplayScreens {
    Scanner myScanner = new Scanner(System.in);

    private DisplayScreens(){

    }

    //home screen
    public String displayHomeScreen(){
        String homeScreen = String.format("""
                Hello! Would you like to 
                1) Make a new order
                2) Exit
                Please Select an option!                
                """);
        return homeScreen;
    }

    //order screen
    public String displayOrderScreen(){
        String orderScreen = String.format("""
                ---------- Order ----------
                1) Add Sandwhich
                2) Add Drink
                3) Add Chips
                4) Checkout
                0) Cancel order
                """);
        return orderScreen;
    }


    public ArrayList displaySandwhichScreen(Scanner myScanner){
        ArrayList finalResult = null;
        String breadTypeOptions = String.format("""
                what type of bread would you like?
                1) white
                2) Wheat
                3) Rye
                4) Wrap
                """);
        String breadType = myScanner.nextLine();

        do {
            String breadResult = switch(breadType) {
                case "1" -> "white";
                case "2" -> "wheat";
                case "3" -> "rye";
                case "4" -> "wrap";
                default -> {
                    System.out.println("Try Again!");
                    yield "unknown";
                }
            };
        } while (!breadType.equals("1") && !breadType.equals("2") && !breadType.equals("3") && !breadType.equals("4"));


        String breadSizeOptions = String.format("""
                Sandwhich size:
                1) 4"
                2) 8"
                3) 12"
                """);
        String breadSize = myScanner.nextLine();
        switch (breadSize) {

        }

        String toppingOptions = String.format("""
                Topping options:
                1) Meat
                2) Cheese 
                3) other Toppings
                4) Select Sauces
                5) No toppings
                """);
        String toppingResult;
        String topping = myScanner.nextLine();
        switch (topping) {
            case "1": toppingResult = meatMenu();
            case "2": toppingResult = cheeseMenu();
            case "3": toppingResult = otherMenu();
            case "4": toppingResult = sauceMenu();
            case "5": toppingOptions = null;
            default:
                System.out.println("Try Again! Invalid selection! NOT ON THE TABLE!");
        }

        String toastOption = String.format("""
                Would you like a toasted Sandwich? Y/n
                """);
        String toast = myScanner.nextLine();

    }

    public void meatMenu(){
        System.out.println("""
                Your meat options:
                 1) Meats
                 2) steak
                 3) ham
                 4) salami
                 5) roast beef
                 6) chicken
                 7) bacon
                 
                """);
    }

    public void displayDrinkScreen(){

    }

    public void displayCheckout(){

    }
}
