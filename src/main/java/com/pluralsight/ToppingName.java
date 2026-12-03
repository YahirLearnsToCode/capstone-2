package com.pluralsight;

public enum ToppingName {
    // Premium meat toppings
    PEPPERONI(ToppingType.MEAT, "Pepperoni"),
    SAUSAGE(ToppingType.MEAT, "Sausage"),
    HAM(ToppingType.MEAT, "Ham"),
    BACON(ToppingType.MEAT, "Bacon"),
    CHICKEN(ToppingType.MEAT, "Chicken"),
    MEATBALL(ToppingType.MEAT, "MeatBall"),

    // Premium cheese toppings
    MOZZARELLA(ToppingType.CHEESE, "Mozarella"),
    PARMESAN(ToppingType.CHEESE, "Parmesan"),
    RICOTTA(ToppingType.CHEESE, "Ricotta"),
    GOATCHEESE(ToppingType.CHEESE, "Goat Cheese"),
    FETA(ToppingType.CHEESE, "Feta"),

    // Regular toppings
    ONIONS(ToppingType.REGULAR, "Onions"),
    MUSHROOMS(ToppingType.REGULAR, "Mushrooms"),
    BELLPEPPERS(ToppingType.REGULAR, "Bell Peppers"),
    OLIVES(ToppingType.REGULAR, "Olives"),
    TOMATOES(ToppingType.REGULAR, "Tomatoes"),
    SPINACH(ToppingType.REGULAR, "Spinach"),
    BASIL(ToppingType.REGULAR, "Basil"),
    PINEAPPLE(ToppingType.REGULAR, "Pineapple"),
    ANCHOVIES(ToppingType.REGULAR, "Anchovies"),

    //Sauce Toppings
    MARINARA(ToppingType.SAUCE, "Marinara"),
    ALFREDO(ToppingType.SAUCE, "Alfredo"),
    PESTO(ToppingType.SAUCE, "Pesto"),
    BBQ(ToppingType.SAUCE, "BBQ"),
    BUFFALO(ToppingType.SAUCE, "Buffalo"),
    OLIVEOIL(ToppingType.SAUCE, "Olive Oil"),

    //Side Options
    REDPEPPER(ToppingType.SIDE, "Red Pepper"),
    SIDEOFPARM(ToppingType.SIDE, "Parmesan")
    ;

    //Assigns a topping type to each topping on the menu
    private final ToppingType toppingType;
    private final String name;

    //setting a name to each Enum for easy display name on menus
    ToppingName(ToppingType toppingType, String name) {
        this.toppingType = toppingType;
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public ToppingType getType() {
        return this.toppingType;
    }

}
