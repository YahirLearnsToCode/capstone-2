package com.pluralsight;

import java.math.BigDecimal;

public class GarlicKnots extends OrderItem{
    private final static BigDecimal price = new BigDecimal("1.50");

    public GarlicKnots() {
        super("Garlic Knots");
    }

    @Override
    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public void printSummary() {
        System.out.println(PizzaStoreArt.bold("Garlic Knots") + " ~ $" + getPrice());
    }

    @Override
    public String getReceiptString() {
        return "Garlic Knots ~ $" + getPrice() + "\n";
    }
}
