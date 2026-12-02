package ui;

import models.*;

import java.util.ArrayList;
import java.util.Scanner;

public class SandwhichScreen {
    public static ArrayList displaySandwhichScreen(Scanner methodScanner) {
        ArrayList finalResult = null;
        String breadType = chooseBread(methodScanner);
        finalResult.add(breadType);
        int breadSize = breadSizeOption(methodScanner);
        finalResult.add(breadSize);
        Boolean isToast = getToast(methodScanner);
        finalResult.add(isToast);
        return finalResult;
    }

    private static Boolean getToast(Scanner methodScanner) {
        Boolean breakPoint = true;
        Boolean isToast;
        do {
            System.out.println("Would you like a toasted Sandwich? Y/n");
            String userInput = methodScanner.nextLine();
            isToast = switch (userInput.toLowerCase()) {
                case "y" -> true;
                case "n" -> false;
                default -> {
                    System.out.println("Invalid Input! TRY AGAIN!");
                    yield null;
                }
            };
            if (isToast || !isToast) {
                breakPoint = false;
            }
        } while(breakPoint);
        return isToast;
    }

    private ArrayList<Topping> toppingOptions(Scanner methodScanner) {
        ArrayList<Topping> allToppings = new ArrayList<>();
        boolean breakPoint = true;
        do {
            System.out.println("""
                    Topping options:
                    1) Meat
                    2) Cheese
                    3) other Toppings
                    4) Select Sauces
                    5) No toppings
                    """);
            String topping = methodScanner.nextLine();
            switch (topping) {
                case "1" -> allToppings.add(new Topping(meatMenu(methodScanner)));
                case "2" -> allToppings.add(new Topping(cheeseMenu(methodScanner)));
                case "3" -> allToppings.add(new Topping(otherMenu(methodScanner)));
                case "4" -> allToppings.add(new Topping(sauceMenu(methodScanner)));
                case "5" -> breakPoint = false;
                default -> System.out.println("Try Again! Invalid selection! NOT ON THE TABLE!");
            };
        } while (breakPoint);
        return allToppings;
    }

    public Meat meatMenu(Scanner methodScanner) {
        int userInput = 0;
        Meat picked = null;
        do {
            for (int i = 0; i < Meat.values().length; i++) {
                System.out.println((i + 1 )+") " + Meat.values()[i]); //loops through each Meat Enum
            }
            try{
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch(NumberFormatException e) {
                System.out.println("Better Luck Typing Next time :)");
            }
            if (userInput >= 1 && userInput <= Meat.values().length){
                picked = Meat.values()[ userInput - 1 ];
            } else {
                System.out.println("Try Again!");
            }
        } while(picked == null);
        return picked;
    }
    public Cheese cheeseMenu(Scanner methodScanner) {
        int userInput = 0;
        Cheese picked = null;
        do {
            for (int i = 0; i < Cheese.values().length; i++) {
                System.out.println(i + 1 + ") " + Cheese.values()[i]);
                try {
                    userInput = Integer.parseInt(methodScanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Better Luck Typing Next time :D");
                }
                if (userInput >= 1 && userInput <= Cheese.values().length){
                    picked = Cheese.values()[ userInput - 1];
                } else {
                    System.out.println("Try Again!");
                }
            }
        } while (picked == null);
        return picked;
    }

    public RegularToppings otherMenu(Scanner methodScanner) {
        int userInput = 0;
        RegularToppings picked = null;
        do {
            for (int i = 0; i < RegularToppings.values().length; i++) {
                System.out.println((i + 1) + ") " + RegularToppings.values()[i]);
            }
            try {
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch (NumberFormatException e){
                System.out.println("Better Luck Typing next Time :]");
            }
            if(userInput >= 1 && userInput <= RegularToppings.values().length){
                picked = RegularToppings.values()[userInput - 1];
            } else{
                System.out.println("TRY AGAIN!!");
            }
        } while (picked == null);
        return picked;
    }

    public Sauce sauceMenu(Scanner methodScanner) {
        int userInput = 0;
        Sauce picked = null;
        do {
            for (int i = 0; i < Sauce.values().length; i++) {
                System.out.println((i + 1) + ") " + Sauce.values()[i]);
            }
            try{
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch(NumberFormatException e) {
                System.out.println("Better Luck Typing next Time :P");
            }
            if (userInput >= 1 && userInput <= Sauce.values().length){
                picked = Sauce.values()[userInput - 1];
            } else {
                System.out.println("TRY AGAIN!!!");
            }
        } while(picked == null);
        return picked;
    }

    private static int breadSizeOption(Scanner methodScanner) {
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
        } while (size == 0);
        return size;
    }

    private static String chooseBread(Scanner methodScanner) {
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
