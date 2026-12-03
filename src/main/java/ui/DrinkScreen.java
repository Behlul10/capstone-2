package ui;

import models.Drink;
import models.DrinkOption;
import models.DrinkSize;

import java.util.ArrayList;
import java.util.Scanner;

public class DrinkScreen {
    public static Drink displayDrinkScreen(Scanner methodScanner) {
        do {
            try {
                return new Drink(getDrinkName(methodScanner), getDrinkSize(methodScanner));
            } catch () {
                System.out.println("TRY AGAIN!");
            }
        } while (true);
    }

    private static DrinkOption getDrinkName(Scanner methodScanner) {
        int userInput = 0;
        DrinkOption picked = null;
        do {
            for (int i = 0; i < DrinkOption.values().length; i++) {
                System.out.println((i + 1) + ") " + DrinkOption.values()[i]);
            }
            try {
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Better Luck Typing next Time :P");
            }
            if (userInput >= 1 && userInput <= DrinkOption.values().length) {
                picked = DrinkOption.values()[userInput - 1];
            } else {
                System.out.println("TRY AGAIN!!!");
            }
        } while (picked == null);
        return picked;
    }

    private static DrinkSize getDrinkSize(Scanner methodScanner) {
        int userInput = 0;
        DrinkSize pickedSize = null;
        System.out.println("Pick a drink size, Good Human");
        do {
            for (int i = 0; i < DrinkSize.values().length; i++) {
                System.out.println((i + 1) + ") " + DrinkSize.values()[i]);
            }
            try {
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("TRY ONE MORE TIME!");
            }
            if (userInput >= 1 && userInput <= DrinkOption.values().length) {
                pickedSize = DrinkSize.values()[userInput - 1];
            } else {
                System.out.println("TRY AGAIN!!!");
            }
        } while (pickedSize == null);
        return pickedSize;
    }

}
