package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends OrderItem{
    private final DrinkFlavor flavor;

    public Drink(Size size, DrinkFlavor flavor) {
        super(flavor.getName(), size);
        this.flavor = flavor;
    }

    @Override
    public BigDecimal getPrice() {
        return switch (getSize()) {
            case SMALL -> new BigDecimal("2.00");
            case MEDIUM -> new BigDecimal("2.50");
            case LARGE -> new BigDecimal("3.00");
        };
    }

    @Override
    public void printSummary() {
        System.out.println(PizzaStoreArt.bold("Drink") + " ~ $" + getPrice());
        System.out.println("  " + PizzaStoreArt.bold("Flavor:") + " " + getName());
        System.out.println("  " + PizzaStoreArt.bold("Size:") + " " + getSize());
    }

    @Override
    public String getReceiptString() {
        String drinkSummary = "Drink ~ $" + getPrice() + "\n";
        drinkSummary += "  Flavor: " + getName() + "\n";
        drinkSummary += "  Size: " + getSize() + "\n";
        return drinkSummary;
    }
}
