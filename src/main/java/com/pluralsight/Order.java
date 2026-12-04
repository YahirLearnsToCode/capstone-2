package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
        System.out.print(PizzaStoreArt.bold("Your Choice: "));
        String input = MainApplication.userInput.nextLine().trim();

        try {
            int choice = Integer.parseInt(input);
            switch (choice) {
                case 1 -> addPizzaItem();
                case 2 -> addDrinkItem();
                case 3 -> addGarlicKnotsItem();
                case 4 -> {
                    return checkout();
                }
                case 0 -> {
                    return cancelOrder();
                }
                default -> System.out.println(PizzaStoreArt.orange("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }

        } catch (NumberFormatException e) {
            System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
        }
        return true;
    }

    public static void addPizzaItem() {
        PizzaStoreArt.addPizzaItemHeader();
        System.out.println(PizzaStoreArt.bold("It's Pizza Time !"));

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
        if (confirmPizza(pizzaItem)) {
            addItemToCart(pizzaItem);
        }

    }

    public static Size promptPizzaSize() {
        while (true) {
            System.out.println(PizzaStoreArt.bold("What Size Pizza Would You like To Order?\n"));
            PizzaStoreArt.pizzaSizeOptions();
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> {
                        System.out.println(PizzaStoreArt.bold("Preparing a Small Pizza...\n"));
                        return Size.SMALL;
                    }
                    case 2 -> {
                        System.out.println(PizzaStoreArt.bold("Preparing a Medium Pizza...\n"));
                        return Size.MEDIUM;
                    }
                    case 3 -> {
                        System.out.println(PizzaStoreArt.bold("Preparing a Large Pizza...\n"));
                        return Size.LARGE;
                    }
                    default -> System.out.println(PizzaStoreArt.orange("Enter a Valid Choice.\n"));
                }
            } catch (NumberFormatException e) {
                System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    public static CrustType promptCrustType() {
        while (true) {
            System.out.println(PizzaStoreArt.bold("Which Pizza Crust Would You Like?"));
            PizzaStoreArt.crustTypeOptions();
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> {
                        System.out.println(PizzaStoreArt.bold("Thin Crust? Got it..\n"));
                        return CrustType.THIN;
                    }
                    case 2 -> {
                        System.out.println(PizzaStoreArt.bold("Regular Crust? No Problem..\n"));
                        return CrustType.REGULAR;
                    }
                    case 3 -> {
                        System.out.println(PizzaStoreArt.bold("Thick Crust Is Even Better When It's Stuffed Crust..\n"));
                        return CrustType.THICK;
                    }
                    case 4 -> {
                        System.out.println(PizzaStoreArt.bold("Cauliflower.Trying To Cut Down On Those Carbs I See..\n"));
                        return CrustType.CAULIFLOWER;
                    }
                    default ->
                            System.out.println(PizzaStoreArt.orange("\"" + input + "\"" + " Is Not a Valid Choice\n"));
                }
            } catch (NumberFormatException e) {
                System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    public static boolean promptStuffedCrust() {
        while (true) {
            System.out.println(PizzaStoreArt.bold("Would You Like Stuffed Crust? Y/N"));
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
            String input = MainApplication.userInput.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println(PizzaStoreArt.red("Choice Cannot Be Blank\n"));
                continue;
            }

            switch (input.toUpperCase()) {
                case "Y" -> {
                    System.out.println(PizzaStoreArt.bold("Stuffed Crust, You Got it..\n"));
                    return true;
                }
                case "N" -> {
                    System.out.println(PizzaStoreArt.bold("No Problem, Stuffed Crust Isn't For Everyone..\n"));
                    return false;
                }
                default -> System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    public static void promptMeatTopping(Pizza pizza) {
        while (true) {
            System.out.println(PizzaStoreArt.bold("Would You Like Any Meat Toppings?\n"));

            ArrayList<ToppingName> listOfToppings = new ArrayList<>(List.of(
                    ToppingName.PEPPERONI,
                    ToppingName.SAUSAGE,
                    ToppingName.HAM,
                    ToppingName.BACON,
                    ToppingName.CHICKEN,
                    ToppingName.MEATBALL));

            pizza.printToppingOptions(listOfToppings);
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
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
                        System.out.println(PizzaStoreArt.bold("Moving On..\n"));
                        return;
                    }
                    default ->
                            System.out.println(PizzaStoreArt.orange("\"" + input + "\"" + " Is Not a Valid Choice\n"));
                }
            } catch (NumberFormatException e) {
                System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    public static void promptCheeseTopping(Pizza pizza) {
        while (true) {
            System.out.println(PizzaStoreArt.bold("Would You Like Any Cheese Toppings?\n"));
            ArrayList<ToppingName> listOfToppings = new ArrayList<>(List.of(
                    ToppingName.MOZZARELLA,
                    ToppingName.PARMESAN,
                    ToppingName.RICOTTA,
                    ToppingName.GOATCHEESE,
                    ToppingName.FETA));
            pizza.printToppingOptions(listOfToppings);
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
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
                        System.out.println(PizzaStoreArt.bold("Moving On..\n"));
                        return;
                    }
                    default ->
                            System.out.println(PizzaStoreArt.orange("\"" + input + "\"" + " Is Not a Valid Choice\n"));
                }
            } catch (NumberFormatException e) {
                System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    public static void promptRegularTopping(Pizza pizza) {
        while (true) {
            System.out.println(PizzaStoreArt.bold("Choose Your Regular Toppings:\n"));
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
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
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
                        System.out.println(PizzaStoreArt.bold("Moving On..\n"));
                        return;
                    }
                    default ->
                            System.out.println(PizzaStoreArt.orange("\"" + input + "\"" + " Is Not a Valid Choice\n"));
                }
            } catch (NumberFormatException e) {
                System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    //returns after adding 1 sauce because a pizza only has one sauce base
    public static void promptSauce(Pizza pizza) {
        while (true) {
            System.out.println(PizzaStoreArt.bold("Choose Your Sauce:\n"));
            ArrayList<ToppingName> listOfToppings = new ArrayList<>(List.of(
                    ToppingName.MARINARA,
                    ToppingName.ALFREDO,
                    ToppingName.PESTO,
                    ToppingName.BBQ,
                    ToppingName.BUFFALO,
                    ToppingName.OLIVEOIL));
            pizza.printToppingOptions(listOfToppings);
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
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
                        System.out.println(PizzaStoreArt.bold("Moving On..\n"));
                        return;
                    }
                    default ->
                            System.out.println(PizzaStoreArt.orange("\"" + input + "\"" + " Is Not a Valid Choice\n"));
                }
            } catch (NumberFormatException e) {
                System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    public static void promptSide(Pizza pizza) {
        while (true) {
            System.out.println(PizzaStoreArt.bold("Do You Want Any Sides? - (psst they're free)\n"));
            ArrayList<ToppingName> listOfToppings = new ArrayList<>(List.of(
                    ToppingName.REDPEPPER,
                    ToppingName.SIDEOFPARM));
            pizza.printToppingOptions(listOfToppings);
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> pizza.addPizzaTopping(ToppingName.REDPEPPER);
                    case 2 -> pizza.addPizzaTopping(ToppingName.SIDEOFPARM);
                    case 0 -> {
                        System.out.println(PizzaStoreArt.bold("Moving On..\n"));
                        return;
                    }
                    default ->
                            System.out.println(PizzaStoreArt.orange("\"" + input + "\"" + " Is Not a Valid Choice\n"));
                }
            } catch (NumberFormatException e) {
                System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    public static boolean cancelOrder() {
        if (cancelOrderConfirmation()) {
            orderItems.clear();
            System.out.println(PizzaStoreArt.blue("Order Cancelled. Returning to Home Screen...\n"));
            return false;
        }
        System.out.println(PizzaStoreArt.blue("No Changes Made. Returning To Order Screen...\n"));
        return true;
    }

    public static boolean cancelOrderConfirmation() {
        while (true) {
            System.out.println(PizzaStoreArt.bold("Are You Sure You Want to Cancel Your Order? Y/N"));
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
            String input = MainApplication.userInput.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println(PizzaStoreArt.red("Choice Cannot Be Blank\n"));
                continue;
            }

            switch (input.toUpperCase()) {
                case "Y" -> {
                    return true;
                }
                case "N" -> {
                    return false;
                }
                default -> System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    public static void addItemToCart(OrderItem orderItem) {
        orderItems.add(orderItem);
        System.out.println(PizzaStoreArt.blue("Your " + orderItem.getName() + " Has Been Added To Your Cart"));
        System.out.println(PizzaStoreArt.bold("Go To Checkout To View All Of Your Pending Orders"));
    }

    public static boolean addGarlicKnotsItem() {
        while (true) {
            PizzaStoreArt.garlicKnotsHeader();
            System.out.println(PizzaStoreArt.bold("Would You Like Some Garlic Knots For +$1.50? Y/N "));
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
            String input = MainApplication.userInput.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println(PizzaStoreArt.red("Choice Cannot Be Blank\n"));
                continue;
            }

            switch (input.toUpperCase()) {
                case "Y" -> {
                    System.out.println(PizzaStoreArt.bold("You Can Never Go Wrong With Garlic Knots\n"));
                    addItemToCart(new GarlicKnots());
                    return true;
                }
                case "N" -> {
                    System.out.println(PizzaStoreArt.bold("No Problem, No Garlic Knots Added...\n"));
                    return false;
                }
                default -> System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    public static void addDrinkItem() {
        PizzaStoreArt.drinkScreenHeader();

        Size drinkSize = promptDrinkSize();
        DrinkFlavor flavor = promptDrinkFlavor();

        //Creating a pizza with their size, crust type, and stuffed crust choice
        Drink drinkItem = new Drink(drinkSize, flavor);

        addItemToCart(drinkItem);
    }

    private static DrinkFlavor promptDrinkFlavor() {
        while (true) {
            System.out.println(PizzaStoreArt.bold("Which Drink Would You Like?"));
            PizzaStoreArt.drinkFlavorOptions();
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> {
                        System.out.println(PizzaStoreArt.bold("Pepsi? Got it..\n"));
                        return DrinkFlavor.PEPSI;
                    }
                    case 2 -> {
                        System.out.println(PizzaStoreArt.bold("Coke? No Problem..\n"));
                        return DrinkFlavor.COKE;
                    }
                    case 3 -> {
                        System.out.println(PizzaStoreArt.bold("Ginger Ale Coming Right Up..\n"));
                        return DrinkFlavor.GINGER_ALE;
                    }
                    case 4 -> {
                        System.out.println(PizzaStoreArt.bold("Seltzer Water Is Good For The Soul..\n"));
                        return DrinkFlavor.SELTZER_WATER;
                    }
                    case 5 -> {
                        System.out.println(PizzaStoreArt.bold("Ice Cold Water Goes a Long Way..\n"));
                        return DrinkFlavor.WATER;
                    }
                    case 6 -> {
                        System.out.println(PizzaStoreArt.bold("Orange Fanta is The Best Fanta Flavor..\n"));
                        return DrinkFlavor.ORANGE_FANTA;
                    }
                    case 7 -> {
                        System.out.println(PizzaStoreArt.bold("The Sprite That Hits Just Right..\n"));
                        return DrinkFlavor.SPRITE;
                    }
                    default ->
                            System.out.println(PizzaStoreArt.orange("\"" + input + "\"" + " Is Not a Valid Choice\n"));
                }
            } catch (NumberFormatException e) {
                System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    private static Size promptDrinkSize() {
        while (true) {
            System.out.println(PizzaStoreArt.bold("What Size Drink Would You like To Order?\n"));
            PizzaStoreArt.drinkSizeOptions();
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> {
                        System.out.println(PizzaStoreArt.bold("Canned Drink Coming Right Up...\n"));
                        return Size.SMALL;
                    }
                    case 2 -> {
                        System.out.println(PizzaStoreArt.bold("20oz Bottle Coming Right Up...\n"));
                        return Size.MEDIUM;
                    }
                    case 3 -> {
                        System.out.println(PizzaStoreArt.bold("2 Liter Bottle Coming Right Up...\n"));
                        return Size.LARGE;
                    }
                    default -> System.out.println(PizzaStoreArt.orange("Enter a Valid Choice.\n"));
                }
            } catch (NumberFormatException e) {
                System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }

    public static boolean checkout() {
        PizzaStoreArt.checkoutHeader();

        if (orderItems.isEmpty()) {
            System.out.println(PizzaStoreArt.orange("WOW! That's a Whole Lot Of Empty. Add Something First!\n"));
            return true;
        }

        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : orderItems) {
            item.printSummary();
            System.out.println();
            total = total.add(item.getPrice());
        }
        System.out.println(PizzaStoreArt.bold("Order Total: $" + total + "\n"));

        if (checkoutConfirmation()) {
            System.out.println(PizzaStoreArt.blue("Your Order Has Been Placed. Thank You Very Much :)\n"));
            saveReceipt();
            orderItems.clear();
            return false;
        }
        orderItems.clear();
        System.out.print(PizzaStoreArt.blue("Order Deleted...\n"));
        System.out.println(PizzaStoreArt.bold("Returning To Home Screen...\n"));
        return false;
    }

    public static boolean checkoutConfirmation() {
        while (true) {
            System.out.println(PizzaStoreArt.bold("Are You Ready To Place Your Order? Y/N"));
            System.out.println(PizzaStoreArt.orange("WARNING! Selecting" + "\" " + "N" + " \"" + "Will Delete Your Order"));
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
            String input = MainApplication.userInput.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println(PizzaStoreArt.orange("Choice Cannot Be Blank"));
                continue;
            }

            switch (input.toUpperCase()) {
                case "Y" -> {
                    return true;
                }
                case "N" -> {
                    return false;
                }
                default -> System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice"));
            }
        }
    }

    private static void saveReceipt() {
        LocalDateTime currentDateTime = LocalDateTime.now();
        String fileName = currentDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";

        try (BufferedWriter buffWriter = new BufferedWriter(new FileWriter("src/main/resources/Receipts/" + fileName))) {
            BigDecimal total = BigDecimal.ZERO;

            buffWriter.write(PizzaStoreArt.homeScreenShopLogo() + "\n");

            for (OrderItem item : orderItems) {
                buffWriter.write(item.getReceiptString());
                buffWriter.write("\n");
                total = total.add(item.getPrice());
            }

            buffWriter.write("Order Total: $" + total + "\n");
            System.out.println(PizzaStoreArt.blue("Your Receipt Is Saved: " + fileName));

        } catch (IOException e) {
            System.out.println(PizzaStoreArt.red("Could Not Save Receipt"));
        }
    }

    private static boolean confirmPizza(Pizza pizzaItem) {
        System.out.println(PizzaStoreArt.bold("Pizza Summary:\n"));
        pizzaItem.printSummary();
        System.out.println();

        while (true) {
            System.out.println(PizzaStoreArt.bold("Is Everything To Your Liking?"));
            System.out.println(""" 
                    1) Get To Cookin Good Lookin
                    2) Throw Out This Pizza""");
            System.out.print(PizzaStoreArt.bold("Your Choice: "));
            String input = MainApplication.userInput.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> {
                        return true;
                    }
                    case 2 -> {
                        System.out.println(PizzaStoreArt.blue("Pizza Thrown Out...\n"));
                        return false;
                    }
                    default ->
                            System.out.println(PizzaStoreArt.orange("\"" + input + "\"" + " Is Not a Valid Choice\n"));
                }
            } catch (NumberFormatException e) {
                System.out.println(PizzaStoreArt.red("\"" + input + "\"" + " Is Not a Valid Choice\n"));
            }
        }
    }
}
