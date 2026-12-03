package com.pluralsight;

public class PizzaStoreArt {
    //region Homescreen Art Methods
    public static void homeScreenShopLogo() {
        String logo = """                                            
                              ┓
                ┏ ┏┓ ┓┏     ┏ ┣┓ ┏┓ ┏┓ ┏ ┏┓
                ┛ ┗┻ ┗┫     ┗ ┛┗ ┗  ┗  ┛ ┗
                      ┛
                ━━━━━━━━━━━━━━━━━━━━━━━━━━━
                """;
        System.out.print(logo);
    }

    public static void homeScreenUserOptions() {
        String options = """  
                What Can I Help You With? :)
                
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
        System.out.print(header);
    }

    public static void orderMenuOptions() {
        String options = """ 
                What Can I Get For You? :)
                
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
        System.out.print(header);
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

    //endregion
}