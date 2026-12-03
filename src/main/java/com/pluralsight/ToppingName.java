package com.pluralsight;

public enum ToppingName {
    // Premium meat toppings
    PEPPERONI(ToppingType.MEAT),
    SAUSAGE(ToppingType.MEAT),
    HAM(ToppingType.MEAT),
    BACON(ToppingType.MEAT),
    CHICKEN(ToppingType.MEAT),
    MEATBALL(ToppingType.MEAT),

    // Premium cheese toppings
    MOZZARELLA(ToppingType.CHEESE),
    PARMESAN(ToppingType.CHEESE),
    RICOTTA(ToppingType.CHEESE),
    GOATCHEESE(ToppingType.CHEESE),
    FETA(ToppingType.CHEESE),

    // Regular toppings
    ONIONS(ToppingType.REGULAR),
    MUSHROOMS(ToppingType.REGULAR),
    BELLPEPPERS(ToppingType.REGULAR),
    OLIVES(ToppingType.REGULAR),
    TOMATOES(ToppingType.REGULAR),
    SPINACH(ToppingType.REGULAR),
    BASIL(ToppingType.REGULAR),
    PINEAPPLE(ToppingType.REGULAR),
    ANCHOVIES(ToppingType.REGULAR),

    //Sauce Toppings
    MARINARA(ToppingType.SAUCE),
    ALFREDO(ToppingType.SAUCE),
    PESTO(ToppingType.SAUCE),
    BBQ(ToppingType.SAUCE),
    BUFFALO(ToppingType.SAUCE),
    OLIVEOIL(ToppingType.SAUCE),

    //Side Options
    REDPEPPER(ToppingType.SIDE),
    SIDEOFPARM(ToppingType.SIDE)
    ;

    //Assigns a topping type to each topping on the menu
    private final ToppingType toppingType;
    private boolean hasExtra;

    ToppingName(ToppingType toppingType) {
        this.toppingType = toppingType;
    }

    public ToppingType getType() {
        return this.toppingType;
    }

    //Sets hasExtra to True after being called meaning an extra topping of the exact topping was just added to the pizza
    public void isExtraTopping() {
        this.hasExtra = true;
    }

    //returns whether this topping already has an extra
    public boolean hasExtraTopping() {
        return this.hasExtra;
    }
}
