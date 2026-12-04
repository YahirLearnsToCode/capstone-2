package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;

public class Pizza extends OrderItem {
    private final CrustType crustType;
    private final boolean hasStuffedCrust;

    public Pizza(String name, Size size, CrustType crustType, boolean hasStuffedCrust) {
        super(name, size);
        this.crustType = crustType;
        this.hasStuffedCrust = hasStuffedCrust;
    }

    private final ArrayList<ToppingName> pizzaToppings = new ArrayList<>();
    private final ArrayList<ToppingName> extraToppings = new ArrayList<>();

    // Adding topping to pizza order
    public void addPizzaTopping(ToppingName topping) {
        if (!pizzaToppings.contains(topping)) {
            System.out.println(PizzaStoreArt.blue(topping.getName() + " Added To Pizza\n"));
            pizzaToppings.add(topping);

        } else if (pizzaToppings.contains(topping) && !extraToppings.contains(topping)) {
            System.out.println(PizzaStoreArt.blue("Adding Extra " + topping.getName() + "\n"));
            extraToppings.add(topping);

        } else {
            System.out.println(PizzaStoreArt.orange("This Pizza Already Has Extra " + topping.getName() + "\n"));
        }
    }

    // Print out appropriate topping options list and modify the options list based on topping availability.
    public void printToppingOptions(ArrayList<ToppingName> toppingOptions) {
        int count = 1;
        for (ToppingName topping : toppingOptions) {
            String optionNumber = PizzaStoreArt.bold(count + ") ");
            String toppingName;
            BigDecimal price = null;

            if (!pizzaToppings.contains(topping)) {
                toppingName = topping.getName();
                price = getToppingPrice(topping);

            } else if (pizzaToppings.contains(topping) && !extraToppings.contains(topping)) {
                toppingName = topping.getName() + " (add extra)";
                price = getExtraToppingPrice(topping);

            } else {
                toppingName = topping.getName() + " (extra limit reached)";
            }

            if (price == null) {
                System.out.println(optionNumber + toppingName);
            } else {
                String dashes = "-".repeat(30 - toppingName.length());
                System.out.println(optionNumber + toppingName + " " + dashes + " +$" + price);
            }
            count++;
        }
        System.out.println("0) All Done Here, Next...");
    }

    //Getting base price based on the size of the pizza
    public BigDecimal getBasePrice() {
        return switch (getSize()) {
            case SMALL -> new BigDecimal("8.50");
            case MEDIUM -> new BigDecimal("12.00");
            case LARGE -> new BigDecimal("16.50");
        };
    }

    //Getting base price for cheese and meat. if it's neither than its free
    public BigDecimal getToppingPrice(ToppingName topping) {
        if (topping.getType() == ToppingType.MEAT) {
            return switch (getSize()) {
                case SMALL -> new BigDecimal("1.00");
                case MEDIUM -> new BigDecimal("2.00");
                case LARGE -> new BigDecimal("3.00");
            };
        } else if (topping.getType() == ToppingType.CHEESE) {
            return switch (getSize()) {
                case SMALL -> new BigDecimal("0.75");
                case MEDIUM -> new BigDecimal("1.50");
                case LARGE -> new BigDecimal("2.25");
            };
        }
        return BigDecimal.ZERO;
    }

    //Getting extra topping price for cheese and meat, again, if neither than it's free
    public BigDecimal getExtraToppingPrice(ToppingName topping) {
        if (topping.getType() == ToppingType.MEAT) {
            return switch (getSize()) {
                case SMALL -> new BigDecimal("0.50");
                case MEDIUM -> new BigDecimal("1.00");
                case LARGE -> new BigDecimal("1.50");
            };
        } else if (topping.getType() == ToppingType.CHEESE) {
            return switch (getSize()) {
                case SMALL -> new BigDecimal("0.30");
                case MEDIUM -> new BigDecimal("0.60");
                case LARGE -> new BigDecimal("0.90");
            };
        }
        return BigDecimal.ZERO;
    }

    //Getting total price of the pizza.
    @Override
    public BigDecimal getPrice() {
        BigDecimal totalPrice = getBasePrice();

        for (ToppingName topping : pizzaToppings) {
            totalPrice = totalPrice.add(getToppingPrice(topping));
        }

        for (ToppingName topping : extraToppings) {
            totalPrice = totalPrice.add(getExtraToppingPrice(topping));
        }

        return totalPrice;
    }

    //printing an order summary/breakdown of a pizza
    @Override
    public void printSummary() {
        System.out.println(PizzaStoreArt.bold("Pizza") + " ~ $" + getPrice());
        System.out.println("  " + PizzaStoreArt.bold("Size:") + " " + getSize());
        System.out.println("  " + PizzaStoreArt.bold("Crust:") + " " + crustType);

        if (hasStuffedCrust) {
            System.out.println("  " + PizzaStoreArt.bold("Stuffed Crust"));
        }

        if (!pizzaToppings.isEmpty()) {
            System.out.println("  " + PizzaStoreArt.bold("Toppings:"));
        }

        for (ToppingName topping : pizzaToppings) {
            System.out.println("    " + topping.getName());
            if (extraToppings.contains(topping)) {
                System.out.println("      - Extra " + topping.getName());
            }
        }
    }

    @Override
    public String getReceiptString() {
        String pizzaSummary = "Pizza ~ $" + getPrice() + "\n";
        pizzaSummary += "  Size: " + getSize() + "\n";
        pizzaSummary += "  Crust: " + crustType + "\n";

        if (hasStuffedCrust) {
            pizzaSummary += "  Stuffed Crust\n";
        }

        if (!pizzaToppings.isEmpty()) {
            pizzaSummary += "  Toppings:\n";
        }

        for (ToppingName topping : pizzaToppings) {
            pizzaSummary += "    " + topping.getName() + "\n";
            if (extraToppings.contains(topping)) {
                pizzaSummary += "      - Extra " + topping.getName() + "\n";
            }
        }
        return pizzaSummary;
    }
}
