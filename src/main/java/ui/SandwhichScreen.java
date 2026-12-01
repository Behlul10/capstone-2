package ui;

import java.util.ArrayList;
import java.util.Scanner;

public class SandwhichScreen {
    public ArrayList displaySandwhichScreen(Scanner methodScanner) {
        ArrayList finalResult = null;
        String breadType = this.chooseBread(methodScanner);
        String breadSize = this.breadSizeOption(methodScanner);


        String toastOption = String.format("""
                Would you like a toasted Sandwich? Y/n
                """);
        String toast = myScanner.nextLine();

    }

    private String toppingOptions(Scanner methodScanner){
        do {
            System.out.println("""
                Topping options:
                1) Meat
                2) Cheese 
                3) other Toppings
                4) Select Sauces
                5) No toppings
                """);
            String topping = myScanner.nextLine();
            switch (topping) {
                case "1":
                    toppingResult = meatMenu();
                case "2":
                    toppingResult = cheeseMenu();
                case "3":
                    toppingResult = otherMenu();
                case "4":
                    toppingResult = sauceMenu();
                case "5":
                    toppingOptions = null;
                default:
                    System.out.println("Try Again! Invalid selection! NOT ON THE TABLE!");
            }

        } while(true);
    }

    private int breadSizeOption(Scanner methodScanner) {
        int size = 0;
        do {
            System.out.println("""
                    Sandwhich size:
                    1) 4"
                    2) 8"
                    3) 12"
                    """);
            String userInput = methodScanner.nextLine();
            size = switch (userInput) {
                case "1" -> 4;
                case "2" -> 8;
                case "3" -> 12;
                default -> {
                    System.out.println("TRY AGAIN!");
                    yield 0;
                }
            };
        }while(size == 0);
        return size;
    }

    private String chooseBread(Scanner methodScanner) {
        String breadType;
        boolean breakPoint = true;
        do {
            System.out.println("""
                    what type of bread would you like?
                    1) white
                    2) Wheat
                    3) Rye
                    4) Wrap
                    """);
            String userInput = methodScanner.nextLine();
            breadType = switch (userInput) {
                case "1" -> "white";
                case "2" -> breadType = "wheat";
                case "3" -> breadType = "Rye";
                case "4" -> breadType = "wrap";
                default -> {
                    System.out.println("invalid input");
                    yield "";
                }
            };
        } while (breadType.isEmpty());
        return breadType;
    }


}
