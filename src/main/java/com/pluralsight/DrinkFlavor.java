package com.pluralsight;

public enum DrinkFlavor {
    PEPSI("Pepsi"),
    COKE("Coke"),
    GINGER_ALE("Ginger Ale"),
    SELTZER_WATER("Seltzer Water"),
    WATER("Water"),
    ORANGE_FANTA("Orange Fanta"),
    SPRITE("Sprite");

    private final String name;

    DrinkFlavor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
