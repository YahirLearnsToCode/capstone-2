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

    ToppingName(ToppingType toppingType) {
        this.toppingType = toppingType;
    }

    public ToppingType getType() {
        return this.toppingType;
    }
}
