package com.pluralsight;

public class Pizza extends OrderItem{
    private CrustType crustType;
    private boolean hasStuffedCrust;

    public Pizza(String name, Size size, CrustType crustType, boolean hasStuffedCrust) {
        super(name, size);
        this.crustType = crustType;
        this.hasStuffedCrust = hasStuffedCrust;
    }

    public static void addMeatToPizza() {

    }
}
