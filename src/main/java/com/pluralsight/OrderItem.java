package com.pluralsight;

import java.math.BigDecimal;

public abstract class OrderItem {
    private BigDecimal price;
    private Size size;
    private String name;

    public OrderItem(String name, Size size) {
        this.name = name;
        this.size = size;
    }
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