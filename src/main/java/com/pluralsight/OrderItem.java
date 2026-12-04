package com.pluralsight;

import java.math.BigDecimal;

public abstract class OrderItem {
    private final Size size;
    private final String name;

    public OrderItem(String name, Size size) {
        this.name = name;
        this.size = size;
    }
    public OrderItem (String name) {
        this.name = name;
        this.size = null;
    }

    public abstract BigDecimal getPrice();

    public Size getSize() {
        return this.size;
    }

    public String getName() {
        return this.name;
    }

    public abstract void printSummary();

    // returns a String of an order summary without total price so I can easily write to file
    public abstract String getReceiptString();
}