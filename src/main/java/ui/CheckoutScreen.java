package ui;

import models.Cart;
import models.Item;
import util.MakeReceipt;

import java.util.Scanner;

public class CheckoutScreen {
    public static boolean displayCheckoutScreen(Cart userCart, Scanner methodScanner) {
        String userInput;
        System.out.println("--- CHECK IT OUT ---");
        Boolean gotCorrectAnswer = null;
        for (Item item : userCart.items()) {
            System.out.println(item.getName() + " | $" + item.getValue());
        }
        System.out.println("TOTAL: $" + userCart.CalculateTotalCost());
        do {
            System.out.println("Would you like to complete your purchase? Y/n");
            userInput = methodScanner.nextLine();
            if (userInput.equalsIgnoreCase("y")) {
                MakeReceipt.writeReceipt(userCart); // write Receipt
                gotCorrectAnswer = true;
            } else if (userInput.equalsIgnoreCase("n")){
                gotCorrectAnswer = false;
            } else {
                System.out.println("BAD INPUT!!!");
            }
        } while (gotCorrectAnswer == null);
        return gotCorrectAnswer;
    }

}
