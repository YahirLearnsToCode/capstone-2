package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private static final ArrayList<OrderItems> orderItems = new ArrayList();

    public static void displayOrderScreen() {
        boolean ordering = true;

        while (ordering) {
            PizzaStoreArt.orderScreenHeader();
            PizzaStoreArt.orderMenuOptions();
            ordering = promptUserChoice();
        }
    }

    public static boolean promptUserChoice() {
        System.out.print("Your Choice: ");
        String input = MainApplication.userInput.nextLine().trim();

        try {
            int choice = Integer.parseInt(input);
            switch (choice) {
                case 1 -> addPizzaItem();
                case 2 -> Order.displayOrderScreen();
                case 3 -> Order.displayOrderScreen();
                case 4 -> Order.displayOrderScreen();
                case 0 -> cancelOrder();
                default -> System.out.println("Enter a Valid Choice");
            }

        } catch (NumberFormatException e) {
            System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
        }
        return true;
    }

    public static void addPizzaItem() {
        PizzaStoreArt.addPizzaItemHeader();
        System.out.println("It's Pizza Time !");
        System.out.println("What Type of Crust Would You Like?");
        PizzaStoreArt.promptCrustType(); // TODO: Add Stuffed Crust Option

        System.out.println("Would You Like Any Meat Toppings?");
        PizzaStoreArt.promptMeatChoice();
        System.out.println("Would You Like Any Extra Toppings? +"); //TODO: While Loop For Extra
        PizzaStoreArt.promptMeatChoice();

        System.out.println("Choose Your Cheese Type");
        PizzaStoreArt.promptCheeseChoice();
        System.out.println("Would You Like Extra Cheese? +"); //TODO: While Loop For Extra
        PizzaStoreArt.promptCheeseChoice();

        System.out.println("Choose Your Regular Toppings");
        PizzaStoreArt.promptRegularToppingChoice();
        System.out.println("Would You Like Any Extra Toppings? +"); //TODO: While Loop For Extra
        PizzaStoreArt.promptRegularToppingChoice();
    }

    public static boolean cancelOrder() {
        if (cancelOrderConfirmation()) {
            orderItems.clear();
            System.out.println("Order Cancelled. Returning to Home Screen...");
            return false;
        }
        System.out.println("No Changes Made. Returning to Order Screen... ");
        return true;
    }

    public static boolean cancelOrderConfirmation() {
        while (true) {
            System.out.println("Are You Sure You Want to Cancel Your Order? Y/N");
            String input = MainApplication.userInput.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Choice Cannot Be Blank");
                continue;
            }

            switch (input.toUpperCase()) {
                case "Y" -> {
                    return true;
                }
                case "N" -> {
                    return false;
                }
                default -> System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
            }
        }
    }
}
