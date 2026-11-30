package com.pluralsight;

public class PizzaStoreArt {

    public static void displayHomeScreen() {
        homeScreenShopLogo();
        homeScreenUserOptions();
    }

    public static void homeScreenShopLogo() {
        String menu = """                                            
                              ┓
                ┏ ┏┓ ┓┏     ┏ ┣┓ ┏┓ ┏┓ ┏ ┏┓
                ┛ ┗┻ ┗┫     ┗ ┛┗ ┗  ┗  ┛ ┗
                      ┛
                ━━━━━━━━━━━━━━━━━━━━━━━━━━━
                """;
        System.out.print(menu);
    }

    public static void homeScreenUserOptions() {
        String options = """  
                What Can I Help You With? :)
                
                1) New Order
                0) Exit - exit the application
                """;
        System.out.print(options);
    }
}
