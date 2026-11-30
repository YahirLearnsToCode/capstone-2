package com.pluralsight;

import java.math.BigDecimal;

public abstract class OrderItems extends Order{
    private BigDecimal price;
    private Size size;
    private String name;

    public BigDecimal getPrice() {
        return this.price;
    }

    public Size getSize() {
        return this.size;
    }

    public String getName() {
        return this.name;
    }
}
