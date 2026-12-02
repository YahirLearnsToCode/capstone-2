package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private static final ArrayList<OrderItem> orderItems = new ArrayList();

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
        do {
            PizzaStoreArt.addPizzaItemHeader();
            System.out.println("It's Pizza Time !");
            System.out.println("What Size Pizza Would You like to Order?");

            // Creating a Pizza with users size
            Size pizzaSize = inputPizzaSize();
            OrderItem pizzaItem = new Pizza("Pizza", pizzaSize);

            // Prompting user for Crust Type
            System.out.println("Which Pizza Crust Would You Like?");
            PizzaStoreArt.crustTypeOptions();

            //CrustType crustType = inputCrustTypeChoice(); //Takes in user crust type choice and returns the CrustType enum


//            System.out.println("Would You Like Any Meat Toppings?");
//            PizzaStoreArt.promptMeatChoice();
//            System.out.println("Would You Like Any Extra Toppings? +"); //TODO: While Loop For Extra
//            PizzaStoreArt.promptMeatChoice();
//
//            System.out.println("Choose Your Cheese Type");
//            PizzaStoreArt.promptCheeseChoice();
//            System.out.println("Would You Like Extra Cheese? +"); //TODO: While Loop For Extra
//            PizzaStoreArt.promptCheeseChoice();
//
//            System.out.println("Choose Your Regular Toppings");
//            PizzaStoreArt.promptRegularToppingChoice();
//            System.out.println("Would You Like Any Extra Toppings? +"); //TODO: While Loop For Extra
//            PizzaStoreArt.promptRegularToppingChoice();

        } while (true);
    }

    public static Size inputPizzaSize() {
        while (true) {
            PizzaStoreArt.pizzaSizeOptions();
            System.out.print("Your Choice: ");
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> {
                        return Size.SMALL;
                    }
                    case 2 -> {
                        return Size.MEDIUM;
                    }
                    case 3 -> {
                        return Size.LARGE;
                    }
                    default -> System.out.println("Enter a Valid Choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
            }
        }
    }


//    public static CrustType inputCrustTypeChoice() {
//        PizzaStoreArt.crustTypeOptions(); // TODO: Add Stuffed Crust Option
//        System.out.print("Your Choice: ");
//        String input = MainApplication.userInput.nextLine().trim();
//
//        1) Thin Crust
//        2) Regular Crust
//        3) Thick Crust
//        4) Cauliflower Crust
//
//        try {
//            int choice = Integer.parseInt(input);
//            switch (choice) {
//                case 1 -> {return CrustType.THIN;}
//                case 2 -> Order.displayOrderScreen();
//                case 3 -> Order.displayOrderScreen();
//                case 4 -> Order.displayOrderScreen();
//                case 0 -> cancelOrder();
//                default -> System.out.println("Enter a Valid Choice");
//            }
//
//        } catch (NumberFormatException e) {
//            System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
//        }
//        return CrustType.REGULAR;
//    }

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
