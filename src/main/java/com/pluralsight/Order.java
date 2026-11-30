package com.pluralsight;

import java.util.ArrayList;

public class Order {
    private static final ArrayList<OrderItems> orderItems = new ArrayList();

    public static void displayOrderScreen() {
        PizzaStoreArt.orderScreenHeader();
        PizzaStoreArt.orderMenuOptions();

    }
}
