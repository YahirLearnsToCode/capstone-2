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

    //region Methods used for adding pizza to order and its prompts to user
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
                
                1) Small
                2) Medium
                3) Large
                """;
        System.out.println(prompt);
    }

    public static void crustTypeOptions() {
        String prompt = """
                1) Thin Crust
                2) Regular Crust
                3) Thick Crust
                4) Cauliflower Crust
                """;
        System.out.println(prompt);
    }

    public static void meatToppingOptions() {
        String prompt = """
                1) Pepperoni
                2) Sausage
                3) Ham
                4) Bacon
                5) Chicken
                6) Meatball
                0) All Done Here, Next...
                """;
        System.out.println(prompt);
    }

    public static void cheeseToppingOptions() {
        String prompt = """
                1) Mozzarella
                2) Parmesan
                3) Ricotta
                4) Goat Cheese
                5) Feta
                0) All Done Here, Next...
                """;
        System.out.println(prompt);
    }

    public static void regularToppingOptions() {
        String prompt = """
                1) Onions
                2) Mushrooms
                3) Bell Peppers
                4) Olives
                5) Tomatoes
                6) Spinach
                7) Basil
                8) Pineapple
                9) Anchovies
                0) All Done Here, Next...
                """;
        System.out.println(prompt);
    }

    public static void sauceOptions() {
        String prompt = """
                1) Marinara
                2) Alfredo
                3) Pesto
                4) BBQ
                5) Buffalo
                6) Olive Oil
                0) All Done Here, Next...
                """;
        System.out.println(prompt);
    }

    public static void sideOptions() {
        String prompt = """
                1) Red Pepper
                2) Parmesan
                0) All Done Here, Next...
                """;
        System.out.println(prompt);
    }

    //endregion ##### End of Pizza region ####

    //endregion
}
