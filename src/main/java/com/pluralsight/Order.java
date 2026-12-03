package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private static final ArrayList<OrderItem> orderItems = new ArrayList<>();

    public static void displayOrderScreen() {
        boolean ordering = true;

        while (ordering) {
            PizzaStoreArt.orderScreenHeader();
            PizzaStoreArt.orderMenuOptions();
            ordering = promptOrderChoice();
        }
    }

    public static boolean promptOrderChoice() {
        System.out.print("Your Choice: ");
        String input = MainApplication.userInput.nextLine().trim();

        try {
            int choice = Integer.parseInt(input);
            switch (choice) {
                case 1 -> addPizzaItem();
                case 2 -> Order.displayOrderScreen();
                case 3 -> Order.displayOrderScreen();
                case 4 -> Order.displayOrderScreen();
                case 0 -> {
                    return cancelOrder();
                }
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

        /*
           The user is prompted for a pizza size and crust type before constructing the pizza object.
           This decision was made because the size of the pizza and crust type are unskippable prompts so it's
           simpler to ask for both and then create the pizza object rather than create setters for CrustType/Size.
           This makes sure that there isn't a pizza object without a size or crust.
        */

        //Storing user reponse for pizza size, crust type, and whether they want stuffed crust
        Size pizzaSize = promptPizzaSize();
        CrustType crustType = promptCrustType();
        boolean hasStuffedCrust = promptStuffedCrust();

        //Creating a pizza with their size, crust type, and stuffed crust choice
        Pizza pizzaItem = new Pizza("Pizza", pizzaSize, crustType, hasStuffedCrust);

        //Prompting user for Toppings
        promptMeatTopping(pizzaItem);
        promptCheeseTopping(pizzaItem);
        promptRegularTopping(pizzaItem);
        promptSauce(pizzaItem);
        promptSide(pizzaItem);

        //Adding Pizza to OrderItems List
        addItemToCart(pizzaItem);

    }

    //TODO: Add Custom Topping Options Depending on if the user has selected it or not
    //Prompting user for size
    public static Size promptPizzaSize() {
        while (true) {
            System.out.println("What Size Pizza Would You like To Order?");
            PizzaStoreArt.pizzaSizeOptions();
            System.out.print("Your Choice: ");
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> {
                        System.out.println("Preparing a Small Pizza...");
                        return Size.SMALL;
                    }
                    case 2 -> {
                        System.out.println("Preparing a Medium Pizza");
                        return Size.MEDIUM;
                    }
                    case 3 -> {
                        System.out.println("Preparing a Large Pizza");
                        return Size.LARGE;
                    }
                    default -> System.out.println("Enter a Valid Choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
            }
        }
    }

    //Prompting user for crust type
    public static CrustType promptCrustType() {
        while (true) {
            System.out.println("Which Pizza Crust Would You Like?");
            PizzaStoreArt.crustTypeOptions();
            System.out.print("Your Choice: ");
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> {
                        System.out.println("Thin Crust? Got it..");
                        return CrustType.THIN;
                    }
                    case 2 -> {
                        System.out.println("Regular Crust? No Problem..");
                        return CrustType.REGULAR;
                    }
                    case 3 -> {
                        System.out.println("Thick Crust Is Even Better When It's Stuffed Crust..");
                        return CrustType.THICK;
                    }
                    case 4 -> {
                        System.out.println("Trying To Cut Down On Those Carbs I See..");
                        return CrustType.CAULIFLOWER;
                    }
                    default -> System.out.println("Enter a Valid Choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
            }
        }
    }

    //Prompting user for stuffed crust option
    public static boolean promptStuffedCrust() {
        while (true) {
            System.out.println("Would You Like Stuffed Crust? Y/N");
            String input = MainApplication.userInput.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Choice Cannot Be Blank");
                continue;
            }

            switch (input.toUpperCase()) {
                case "Y" -> {
                    System.out.println("Stuffed Crust, You Got it..");
                    return true;
                }
                case "N" -> {
                    System.out.println("No Problem, Stuffed Crust Isn't For Everyone..");
                    return false;
                }
                default -> System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
            }
        }
    }

    //Prompting user for meat toppings
    public static void promptMeatTopping(Pizza pizza) {
        while (true) {
            System.out.println("Would You Like Any Meat Toppings?");

            ArrayList<ToppingName> listOfToppings = new ArrayList<>(List.of(
                    ToppingName.PEPPERONI,
                    ToppingName.SAUSAGE,
                    ToppingName.HAM,
                    ToppingName.BACON,
                    ToppingName.CHICKEN,
                    ToppingName.MEATBALL));

            pizza.printToppingOptions(listOfToppings);
            System.out.print("Your Choice: ");
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> pizza.addPizzaTopping(ToppingName.PEPPERONI);
                    case 2 -> pizza.addPizzaTopping(ToppingName.SAUSAGE);
                    case 3 -> pizza.addPizzaTopping(ToppingName.HAM);
                    case 4 -> pizza.addPizzaTopping(ToppingName.BACON);
                    case 5 -> pizza.addPizzaTopping(ToppingName.CHICKEN);
                    case 6 -> pizza.addPizzaTopping(ToppingName.MEATBALL);
                    case 0 -> {
                        System.out.println("Moving On..");
                        return;
                    }
                    default -> System.out.println("Enter a Valid Choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
            }
        }
    }

    //Prompting user for cheese toppings
    public static void promptCheeseTopping(Pizza pizza) {
        while (true) {
            System.out.println("Would You Like Any Cheese Toppings?");
            ArrayList<ToppingName> listOfToppings = new ArrayList<>(List.of(
                    ToppingName.MOZZARELLA,
                    ToppingName.PARMESAN,
                    ToppingName.RICOTTA,
                    ToppingName.GOATCHEESE,
                    ToppingName.FETA));
            pizza.printToppingOptions(listOfToppings);
            System.out.print("Your Choice: ");
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> pizza.addPizzaTopping(ToppingName.MOZZARELLA);
                    case 2 -> pizza.addPizzaTopping(ToppingName.PARMESAN);
                    case 3 -> pizza.addPizzaTopping(ToppingName.RICOTTA);
                    case 4 -> pizza.addPizzaTopping(ToppingName.GOATCHEESE);
                    case 5 -> pizza.addPizzaTopping(ToppingName.FETA);
                    case 0 -> {
                        System.out.println("Moving On..");
                        return;
                    }
                    default -> System.out.println("Enter a Valid Choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
            }
        }
    }

    //Prompting user for regular toppings
    public static void promptRegularTopping(Pizza pizza) {
        while (true) {
            System.out.println("Choose Your Regular Toppings:");
            ArrayList<ToppingName> listOfToppings = new ArrayList<>(List.of(
                    ToppingName.ONIONS,
                    ToppingName.MUSHROOMS,
                    ToppingName.BELLPEPPERS,
                    ToppingName.OLIVES,
                    ToppingName.TOMATOES,
                    ToppingName.SPINACH,
                    ToppingName.BASIL,
                    ToppingName.PINEAPPLE,
                    ToppingName.ANCHOVIES));
            pizza.printToppingOptions(listOfToppings);
            System.out.print("Your Choice: ");
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> pizza.addPizzaTopping(ToppingName.ONIONS);
                    case 2 -> pizza.addPizzaTopping(ToppingName.MUSHROOMS);
                    case 3 -> pizza.addPizzaTopping(ToppingName.BELLPEPPERS);
                    case 4 -> pizza.addPizzaTopping(ToppingName.OLIVES);
                    case 5 -> pizza.addPizzaTopping(ToppingName.TOMATOES);
                    case 6 -> pizza.addPizzaTopping(ToppingName.SPINACH);
                    case 7 -> pizza.addPizzaTopping(ToppingName.BASIL);
                    case 8 -> pizza.addPizzaTopping(ToppingName.PINEAPPLE);
                    case 9 -> pizza.addPizzaTopping(ToppingName.ANCHOVIES);
                    case 0 -> {
                        System.out.println("Moving On..");
                        return;
                    }
                    default -> System.out.println("Enter a Valid Choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
            }
        }
    }

    //Prompting user for pizza sauce. returning after adding 1 sauce because a pizza only has one sauce base
    public static void promptSauce(Pizza pizza) {
        while (true) {
            System.out.println("Choose Your Sauce:");
            ArrayList<ToppingName> listOfToppings = new ArrayList<>(List.of(
                    ToppingName.MARINARA,
                    ToppingName.ALFREDO,
                    ToppingName.PESTO,
                    ToppingName.BBQ,
                    ToppingName.BUFFALO,
                    ToppingName.OLIVEOIL));
            pizza.printToppingOptions(listOfToppings);
            System.out.print("Your Choice: ");
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> {
                        pizza.addPizzaTopping(ToppingName.MARINARA);
                        return;
                    }
                    case 2 -> {
                        pizza.addPizzaTopping(ToppingName.ALFREDO);
                        return;
                    }
                    case 3 -> {
                        pizza.addPizzaTopping(ToppingName.PESTO);
                        return;
                    }
                    case 4 -> {
                        pizza.addPizzaTopping(ToppingName.BBQ);
                        return;
                    }
                    case 5 -> {
                        pizza.addPizzaTopping(ToppingName.BUFFALO);
                        return;
                    }
                    case 6 -> {
                        pizza.addPizzaTopping(ToppingName.OLIVEOIL);
                        return;
                    }
                    case 0 -> {
                        System.out.println("Moving On..");
                        return;
                    }
                    default -> System.out.println("Enter a Valid Choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
            }
        }
    }

    //Prompting user for sides on their pizza order.
    public static void promptSide(Pizza pizza) {
        while (true) {
            System.out.println("Do You Want Any Sides? - (psst they're free)");
            ArrayList<ToppingName> listOfToppings = new ArrayList<>(List.of(
                    ToppingName.REDPEPPER,
                    ToppingName.SIDEOFPARM));
            pizza.printToppingOptions(listOfToppings);
            System.out.print("Your Choice: ");
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> pizza.addPizzaTopping(ToppingName.REDPEPPER);
                    case 2 -> pizza.addPizzaTopping(ToppingName.SIDEOFPARM);
                    case 0 -> {
                        System.out.println("Moving On..");
                        return;
                    }
                    default -> System.out.println("Enter a Valid Choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("\"" + input + "\"" + " Is Not a Valid Choice");
            }
        }
    }

    //Cancels the order if user chooses to
    public static boolean cancelOrder() {
        if (cancelOrderConfirmation()) {
            orderItems.clear();
            System.out.println("Order Cancelled. Returning to Home Screen...");
            return false;
        }
        System.out.println("No Changes Made. Returning To Order Screen... ");
        return true;
    }

    //Asks for confirmation to cancel the order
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

    //Adds orderItem to orderItems ArrayList
    public static void addItemToCart(OrderItem orderItem) {
        orderItems.add(orderItem);
        System.out.println("Your " + orderItem.getName() + " Has Been Added To Your Cart");
        System.out.println("Go To Checkout To View All Of Your Pending Orders");
    }
}
