package ui;

import models.*;

import java.util.ArrayList;
import java.util.Scanner;

public class OrderScreen {

    public static void displayOrderScreen(Scanner methodScanner) {
        Cart userCart = new Cart();
        String userInput;
        do {
            if (!userCart.items().isEmpty()) {
                System.out.println("-- Current Cart Items --");
                for (Item item : userCart.items()) {
                    System.out.println(item.getName() + " | $" + item.getValue());
                }
                System.out.println("TOTAL: $" + userCart.CalculateTotalCost());
            } else {
                System.out.println("-- CART IS EMPTY --");
            }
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
                case "1" -> userCart.addItem(SandwhichScreen.displaySandwhichScreen(methodScanner));
                case "2" -> userCart.addItem(DrinkScreen.displayDrinkScreen(methodScanner));
                case "3" -> userCart.addItem(new Chips(ChipsScreen.displayChipsScreen(methodScanner)));
                case "4" -> {
                    if (!userCart.items().isEmpty()) {
                        CheckoutScreen.displayCheckoutScreen(userCart, methodScanner);
                        return;
                    } else {
                        System.out.println("YOU DIDN'T EVEN BUY ANYTHING!");
                    }
                }
                case "0" -> {
                    return;
                }
                default -> System.out.println("-- Invalid input! --");
            }
        } while (true);
    }
}
