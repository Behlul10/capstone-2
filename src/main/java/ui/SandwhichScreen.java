package ui;

import models.*;
import models.enums.*;

import java.util.ArrayList;
import java.util.Scanner;

public class SandwhichScreen {
    public static Sandwhich displaySandwhichScreen(Scanner methodScanner) {
        Bread breadType = chooseBread(methodScanner);
        BreadSize breadSize = breadSizeOption(methodScanner);
        ArrayList<Topping> otherToppings = new ArrayList<>(toppingOptions(methodScanner));
        Boolean isToast = getToast(methodScanner);
        return new Sandwhich(breadSize, breadType, isToast, otherToppings);
    }

    private static Boolean getToast(Scanner methodScanner) {
        Boolean isToast = null;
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
        } while (isToast == null);
        return isToast;
    }

    private static ArrayList<Topping> toppingOptions(Scanner methodScanner) {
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
                case "1" -> {
                    System.out.println("All our meets are Halal Certified!");
                    allToppings.add(new Topping(meatMenu(methodScanner), getIsExtra(methodScanner)));
                }
                case "2" -> allToppings.add(new Topping(cheeseMenu(methodScanner), getIsExtra(methodScanner)));
                case "3" -> allToppings.add(new Topping(otherMenu(methodScanner)));
                case "4" -> allToppings.add(new Topping(sauceMenu(methodScanner)));
                case "5" -> breakPoint = false;
                default -> System.out.println("Try Again! Invalid selection! NOT ON THE TABLE!");
            }
        } while (breakPoint);
        return allToppings;
    }

    public static Meat meatMenu(Scanner methodScanner) {
        int userInput = 0;
        Meat picked = null;
        do {
            for (int i = 0; i < Meat.values().length; i++) {
                System.out.println((i + 1) + ") " + Meat.values()[i].getName()); //loops through each Meat Enum
            }
            try {
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Better Luck Typing Next time :)");
                continue;
            }
            if (userInput >= 1 && userInput <= Meat.values().length) {
                picked = Meat.values()[userInput - 1];
            } else {
                System.out.println("Try Again!");
            }
        } while (picked == null);
        return picked;
    }

    public static Cheese cheeseMenu(Scanner methodScanner) {
        int userInput = 0;
        Cheese picked = null;
        do {
            for (int i = 0; i < Cheese.values().length; i++) {
                System.out.println(i + 1 + ") " + Cheese.values()[i].getName());
            }
            try {
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Better Luck Typing Next time :D");
                continue;
            }
            if (userInput >= 1 && userInput <= Cheese.values().length) {
                picked = Cheese.values()[userInput - 1];
            } else {
                System.out.println("Try Again!");
            }
        } while (picked == null);
        return picked;
    }

    public static RegularToppings otherMenu(Scanner methodScanner) {
        int userInput = 0;
        RegularToppings picked = null;
        do {
            for (int i = 0; i < RegularToppings.values().length; i++) {
                System.out.println((i + 1) + ") " + RegularToppings.values()[i].getName());
            }
            try {
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Better Luck Typing next Time :]");
                continue;
            }
            if (userInput >= 1 && userInput <= RegularToppings.values().length) {
                picked = RegularToppings.values()[userInput - 1];
            } else {
                System.out.println("TRY AGAIN!!");
            }
        } while (picked == null);
        return picked;
    }

    private static boolean getIsExtra(Scanner methodScanner) {
        do {
            System.out.println("Would you like extra? Y/n");
            String userInput = methodScanner.nextLine();
            switch (userInput.toLowerCase()) {
                case "y" -> {
                    return true;
                }
                case "n" -> {
                    return false;
                }
                default -> {
                    System.out.println("Invalid Option!");
                }
            }
        } while (true);
    }

    public static Sauce sauceMenu(Scanner methodScanner) {
        int userInput = 0;
        Sauce picked = null;
        do {
            for (int i = 0; i < Sauce.values().length; i++) {
                System.out.println((i + 1) + ") " + Sauce.values()[i].getName());
            }
            try {
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Better Luck Typing next Time :P");
                continue;
            }
            if (userInput >= 1 && userInput <= Sauce.values().length) {
                picked = Sauce.values()[userInput - 1];
            } else {
                System.out.println("TRY AGAIN!!!");
            }
        } while (picked == null);
        return picked;
    }

    private static BreadSize breadSizeOption(Scanner methodScanner) {
        int userInput = 0;
        BreadSize picked = null;
        do {
            for (int i = 0; i < BreadSize.values().length; i++) {
                System.out.println((i + 1) + ") " + BreadSize.values()[i].getSize());
            }
            try {
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Better Luck Typing next Time :P");
                continue;
            }
            if (userInput >= 1 && userInput <= BreadSize.values().length) {
                picked = BreadSize.values()[userInput - 1];
            } else {
                System.out.println("TRY AGAIN!!!");
            }

        } while (picked == null);
        return picked;
    }

    private static Bread chooseBread(Scanner methodScanner) {
        Bread picked = null;
        int userInput = 0;
        do {
            for (int i = 0; i < Bread.values().length; i++) {
                System.out.println((i + 1) + ") " + Bread.values()[i].getName());
            }
            try {
                userInput = Integer.parseInt(methodScanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Better Luck Typing next Time :P");
                continue;
            }
            if (userInput >= 1 && userInput <= Bread.values().length) {
                picked = Bread.values()[userInput - 1];
            } else {
                System.out.println("TRY AGAIN!!!");
            }
        } while (picked == null);
        return picked;
    }
}
