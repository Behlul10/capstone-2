package ui;

import java.util.ArrayList;
import java.util.Scanner;

public class SandwhichScreen {
    public ArrayList displaySandwhichScreen(Scanner methodScanner) {
        ArrayList finalResult = null;
        String breadType = this.chooseBread(methodScanner);
        int breadSize = this.breadSizeOption(methodScanner);
        Boolean isToast = this.getToast(methodScanner);
    }

    private Boolean getToast(Scanner methodScanner) {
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

    private String toppingOptions(Scanner methodScanner) {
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
            String toppingResult = switch (topping) {
                case "1" -> meatMenu(methodScanner);
                case "2" -> cheeseMenu(methodScanner);
                case "3" -> otherMenu(methodScanner);
                case "4" -> sauceMenu(methodScanner);
                case "5" -> null;
                default -> {
                    System.out.println("Try Again! Invalid selection! NOT ON THE TABLE!");
                    yield null;
                }
            };
        } while (true);
    }

    public String meatMenu(Scanner methodScanner) {
        String userInput;
        String optionResult;
        do {
            System.out.println("""
                    ##### Meat options ####
                    1) steak
                    2) ham
                    3) salami
                    4) roast beef
                    5) chicken
                    6) turkey bacon
                    """);
            userInput = methodScanner.nextLine();
            optionResult = switch (userInput) {
                case "1" -> "steak";
                case "2" -> "ham";
                case "3" -> "salami";
                case "4" -> "roast-beef";
                case "5" -> "chicken";
                case "6" -> "turley-bacon";
                default -> {
                    System.out.println("Try again");
                    yield "";
                }
            };
        } while(true);
        return "";
    }
    public String cheeseMenu(Scanner methodScanner) {
        return "";
    }
    public String otherMenu(Scanner methodScanner) {
        return "";
    }
    public String sauceMenu(Scanner methodScanner) {
        return "";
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
        } while (size == 0);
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
