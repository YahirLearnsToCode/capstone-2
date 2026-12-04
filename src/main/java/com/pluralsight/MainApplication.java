package com.pluralsight;

import java.util.Scanner;

public class MainApplication {
    public static final Scanner userInput = new Scanner(System.in);

    public static void main(String[] args) {
        displayHomeScreen();
    }

    public static void displayHomeScreen() {
        while (true) {
            System.out.println(PizzaStoreArt.red(PizzaStoreArt.homeScreenShopLogo()));
            PizzaStoreArt.homeScreenUserOptions();
            promptUserChoice();
        }
    }

    public static void promptUserChoice() {
        System.out.print(PizzaStoreArt.bold("Your Choice: "));
        String input = userInput.nextLine().trim();

        try {
            int choice = Integer.parseInt(input);
            switch (choice) {
                case 1 -> Order.displayOrderScreen();
                case 0 -> exitWithMessage();
                default -> System.out.println(PizzaStoreArt.orange("Enter a Valid Choice ( 1 or 0 )"));
            }

        } catch (NumberFormatException e) {
            System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
        }
    }

    private static void exitWithMessage() {
        System.out.println(PizzaStoreArt.bold("""
                Thanks for stopping by! :)
                Exiting...
                """));
        System.exit(0);
    }
}
