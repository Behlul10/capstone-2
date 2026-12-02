package ui;

import models.DrinkFlavor;

import java.util.Scanner;

public class DrinkScreen {
    static DrinkFlavor displayDrinkScreen(Scanner methodScanner) {
        int userInput = 0;
        DrinkFlavor picked = null;
        do {
            for (int i = 0; i < DrinkFlavor.values().length; i++) {
                System.out.println((i + 1) + ") " + DrinkFlavor.values()[i]);
            }
            try{
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch(NumberFormatException e) {
                System.out.println("Better Luck Typing next Time :P");
            }
            if (userInput >= 1 && userInput <= DrinkFlavor.values().length){
                picked = DrinkFlavor.values()[userInput - 1];
            } else {
                System.out.println("TRY AGAIN!!!");
            }
        } while(picked == null);
        return picked;
    }

}
