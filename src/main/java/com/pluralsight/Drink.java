package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends OrderItem{
    private final DrinkFlavor flavor;

    public Drink(Size size, DrinkFlavor flavor) {
        super(flavor.getName(), size);
        this.flavor = flavor;
    }

    public DrinkFlavor getFlavor() {
        return flavor;
    }

    @Override
    public BigDecimal getPrice() {
        return switch (getSize()) {
            case SMALL -> new BigDecimal("2.00");
            case MEDIUM -> new BigDecimal("2.50");
            case LARGE -> new BigDecimal("3.00");
        };
    }
}
