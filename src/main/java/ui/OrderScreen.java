package ui;

import java.util.Scanner;

public class OrderScreen {
    public static void displayOrderScreen(Scanner methodScanner){
        String userInput;
        do{
            System.out.println("""
                ---------- Order ----------
                1) Add Sandwhich
                2) Add Drink
                3) Add Chips
                4) Checkout
                0) Cancel order
                """);
            userInput = methodScanner.nextLine();
            switch (userInput) {
                case "1" -> addSandwhich();
                case "2" -> addDrink();
                case "3" -> addChips();
                case "4" -> checkout();
                case "0" -> {
                    return;
                }
                default -> System.out.println("--Invalid input!--");
            }
        } while (true);
    }


}
