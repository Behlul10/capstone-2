package ui;

import java.util.Scanner;

public class HomeScreen {
    public static void displayHomeScreen(Scanner methodScanner){
        Boolean breakPoint = false;
        do{
        String homeScreen = String.format("""
                Hello! Would you like to 
                1) Make a new order
                0) Exit
                Please Select an option!                
                """);
        String userInput = methodScanner.nextLine();
        switch(userInput) {
            case "1" -> OrderScreen.displayOrderScreen(methodScanner);
            case "0" -> { return; }
            default -> System.out.println("Enter a valid option");
        }
        } while(true);
    }
}
