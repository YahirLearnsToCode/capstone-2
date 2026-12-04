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
}
