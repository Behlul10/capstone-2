package ui;

import models.enums.ChipsOptions;

import java.util.Scanner;

public class ChipsScreen {
    public static ChipsOptions displayChipsScreen(Scanner methodScanner){
        int userInput = 0;
        ChipsOptions picked = null;
        do {
            for (int i = 0; i < ChipsOptions.values().length; i++) {
                System.out.println((i + 1) + ") " + ChipsOptions.values()[i].getName());
            }
            try{
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch(NumberFormatException e) {
                System.out.println("Better Luck Typing next Time :P");
                continue;
            }
            if (userInput >= 1 && userInput <= ChipsOptions.values().length){
                picked = ChipsOptions.values()[userInput - 1];
            } else {
                System.out.println("TRY AGAIN!!!");
            }
        } while(picked == null);
        return picked;
    }
}