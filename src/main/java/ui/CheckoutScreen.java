package ui;

import models.Cart;
import models.Item;

import java.util.Scanner;

public class CheckoutScreen {
    public static void displayCheckoutScreen(Cart userCart, Scanner methodScanner){
        String userInput;
        System.out.println("--- CHECK IT OUT ---");
        for (Item item : userCart.items()) {
            System.out.println(item.getName() + " | $" + item.getValue());
        }
        System.out.println("TOTAL: $" + userCart.CalculateTotalCost());
        System.out.println("Would you like to complete your purchase? Y/n");
        userInput = methodScanner.nextLine();
        if (userInput.equalsIgnoreCase("y")) {
            //call recipt writer
        } else {
            return;
        }

    }

}
