import models.Cart;
import ui.HomeScreen;

import java.util.Scanner;

public class MainApplication {
    Cart userCart = new Cart();

    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        String userInput;
        Boolean breakPoint = false;
        do{
        HomeScreen.displayHomeScreen(myScanner);
        } while(breakPoint);
    }
}
