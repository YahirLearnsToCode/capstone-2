package com.pluralsight;

import java.util.ArrayList;

public class Pizza extends OrderItem {
    private final CrustType crustType;
    private final boolean hasStuffedCrust;
    private boolean hasMeat;
    private boolean hasCheese;
    private boolean hasRegularTopping;
    private boolean hasSauce;

    public Pizza(String name, Size size, CrustType crustType, boolean hasStuffedCrust) {
        super(name, size);
        this.crustType = crustType;
        this.hasStuffedCrust = hasStuffedCrust;
        this.hasMeat = false;
        this.hasCheese = false;
        this.hasRegularTopping = false;
        this.hasSauce = false;
    }

    private ArrayList<ToppingName> pizzaToppings = new ArrayList<>();

    public void addPizzaTopping(ToppingName topping) {
        pizzaToppings.add(topping);
        System.out.println(topping.name() + " Added to Pizza");
    }

    public boolean hasMeat() {
        for (ToppingName topping : pizzaToppings) {
            if (topping.getType() == ToppingType.MEAT) {
                this.hasMeat = true;
                return this.hasMeat;
            }
        }
        return this.hasMeat;
    }
}
