package com.pluralsight;

public class PizzaStoreArt {
    // Color for text styles
    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";
    private static final String ORANGE = "\u001B[38;5;208m";
    private static final String RED = "\u001B[38;5;88m";
    private static final String BLUE = "\u001B[38;5;33m";

    public static String blue(String text) {
        return bold(BLUE + text + RESET);
    }

    public static String orange(String text) {
        return bold(ORANGE + text + RESET);
    }

    public static String red(String text) {
        return bold(RED + text + RESET);
    }

    public static String bold(String text) {
        return BOLD + text + RESET;
    }

    //region Homescreen Art Methods
    public static String homeScreenShopLogo() {
        String logo = """                                            
                              ┓
                ┏ ┏┓ ┓┏     ┏ ┣┓ ┏┓ ┏┓ ┏ ┏┓
                ┛ ┗┻ ┗┫     ┗ ┛┗ ┗  ┗  ┛ ┗
                      ┛
                ━━━━━━━━━━━━━━━━━━━━━━━━━━━
                """;
        return logo;
    }

    public static void homeScreenUserOptions() {
        System.out.println(bold("What Can I Help You With?"));
        String options = """  
                
                1) New Order
                0) Exit - exit the application
                """;
        System.out.print(options);
    }

    //endregion

    //region Order Art Methods
    public static void orderScreenHeader() {
        String header = """
                       ┓
                ┏┓ ┏┓ ┏┫ ┏┓ ┏┓     ┏┳┓ ┏┓ ┏┓ ┓┏
                ┗┛ ┛  ┗┻ ┗  ┛      ┛┗┗ ┗  ┛┗ ┗┻
                ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
                """;
        System.out.print(red(header));
    }

    public static void orderMenuOptions() {
        System.out.println(bold("What Can I Get For You? :)"));
        String options = """ 
                
                1) Add Pizza
                2) Add Drink
                3) Add Garlic Knots
                4) Checkout
                0) Cancel Order
                """;
        System.out.print(options);
    }

    //region Methods used for designing pizza order and print its non-changing menu options to user
    public static void addPizzaItemHeader() {
        String header = """
                                   •
                ┓┏ ┏┓ ┓┏ ┏┓     ┏┓ ┓ ┓ ┓ ┏┓
                ┗┫ ┗┛ ┗┻ ┛      ┣┛ ┗ ┗ ┗ ┗┻
                 ┛              ┛
                ━━━━━━━━━━━━━━━━━━━━━━━━━━━
                """;
        System.out.print(red(header));
    }

    public static void pizzaSizeOptions() {
        String prompt = """
                1) Small  ~ $8.50
                2) Medium ~ $12.00
                3) Large  ~ $16.50
                """;
        System.out.print(prompt);
    }

    public static void crustTypeOptions() {
        String prompt = """
                1) Thin Crust
                2) Regular Crust
                3) Thick Crust
                4) Cauliflower Crust
                """;
        System.out.print(prompt);
    }
    //endregion ##### End of Pizza region ####

    public static void drinkScreenHeader() {
        String header = """
                 ┓    •    ┓
                ┏┫ ┏┓ ┓ ┏┓ ┃┏
                ┗┻ ┛  ┗ ┛┗ ┛┗
                ━━━━━━━━━━━━━
                """;
        System.out.print(red(header));
    }

    public static void drinkSizeOptions() {
        String prompt = """
                1) Small  ~ $2.00
                2) Medium ~ $2.50
                3) Large  ~ $3.00
                """;
        System.out.print(prompt);
    }

    public static void drinkFlavorOptions() {
        String prompt = """
                1) Pepsi
                2) Coke
                3) Ginger Ale
                4) Seltzer Water
                5) Water
                6) Orange Fanta
                7) Sprite
                """;
        System.out.print(prompt);
    }

    public static void garlicKnotsHeader() {
        String header = """
                     ┓ •       ┓
            ┏┓ ┏┓ ┏┓ ┃ ┓ ┏     ┃┏ ┏┓ ┏┓ ╋ ┏
            ┗┫ ┗┻ ┛  ┗ ┗ ┗     ┛┗ ┛┗ ┗┛ ┗ ┛
             ┛
            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            """;
        System.out.print(red(header));
    }

    public static void checkoutHeader() {
        String header = """
              ┓       ┓                         ┓
            ┏ ┣┓ ┏┓ ┏ ┃┏     ┏┓ ┓┏ ╋     ┏┓ ┏┓ ┏┫ ┏┓ ┏┓
            ┗ ┛┗ ┗  ┗ ┛┗     ┗┛ ┗┻ ┗     ┗┛ ┛  ┗┻ ┗  ┛
            ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
            """;
        System.out.print(red(header));
    }
    //endregion
}