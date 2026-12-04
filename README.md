# [say cheese] 

> It's a pizza shop POS system ;) i think its pretty cool

<img alt="Home Screen Image" height="300" src="src/main/resources/Images/HomeScreen.png" width="300"/>

---
## About

My application is a pizza shop POS system for a pizza shop called "say cheese".
It allows users to create a pizza, drink, and garlic knot order and customize them to their liking. 
After the user has created their orderItem(s) and is ready to check out, they are given an order summary screen
where they can view all the items they have added to their cart and the total price. The user can choose to discard the entire order
or checkout. When the user checks out, their reciept/order summary will be written to a file with the file name being the Date & Time of when the user checked out.
---
## How To Run

1. Clone the repo
```
git clone https://github.com/YahirLearnsToCode/capstone-2.git
```
2. Open the project in [IntelliJ / your IDE]
3. Run `MainApplication.java`
---
## Capstone UML - Before

<img alt="Class Diagram - Before" height="450" src="src/main/resources/Images/ClassDiagramBefore.png" width="650"/>

---
## Interesting Code - _my little optional fun_

### [Dynamic Topping Menu]

```java
 // Print out appropriate topping options list and modify the options list based on topping availability.
public void printToppingOptions(ArrayList<ToppingName> toppingOptions) {
   int count = 1;
   for (ToppingName topping : toppingOptions) {
      String optionNumber = PizzaStoreArt.bold(count + ") ");
      String toppingName;
      BigDecimal price = null;

      if (!pizzaToppings.contains(topping)) {
         toppingName = topping.getName();
         price = getToppingPrice(topping);

      } else if (pizzaToppings.contains(topping) && !extraToppings.contains(topping)) {
         toppingName = topping.getName() + " (add extra)";
         price = getExtraToppingPrice(topping);

      } else {
         toppingName = topping.getName() + " (extra limit reached)";
      }

      if (price == null) {
         System.out.println(optionNumber + toppingName);
      } else {
         String dashes = "-".repeat(30 - toppingName.length());
         System.out.println(optionNumber + toppingName + " " + dashes + " +$" + price);
      }
      count++;
   }
   System.out.println("0) All Done Here, Next...");
}
```
> This dynamic menu is the piece of coding that im most proud of in this project. 
> This dynamic menu changes its list based on what toppings the user chose and is still currently choosing for the pizza.

### The Impact it Had 

![Github Line Changes Screenshot](src/main/resources/Images/GitHubChange.png)

>This is a screenshot from my github commit when this method was implemented. It removed 60+ lines of code in this file alone.
> Helping me compact all of my code by reducing methods that are similar, and it also made my menu much more descriptive to the user 
> by letting them know exactly what they have on the pizza and what they can and can't add anymore.
 
---

## Challenges & What I Learned

- **[UML Design]:** I had a very hard time creating my UML design for the project. 
Visualizing and theorizing code is hard for me to do especially when it's about an entire program. 
Usually when I code, I go with the flow and add methods, variables, or classes that I might need as I go but for the UML 
you had to have a larger understanding of everything right off the bat. I overcame it by understanding that it doesn't need to be perfect,
but it is really important to at least have some understanding of which classes you may need and how they all relate to eachother and will use eachother.


- **[ENUMS]:** At the begginng i didn't really understand enums and I didn't see why it was much of an attraction to lean on and use. After building the UML design with Enums in mind, 
i realized two things, i need a lot more Enums than I thought, and secondly understanding Enums in order to implement them into this project, would make everything much easier to code.


- **Biggest takeaway:** UML design is a skill that I learned I need to 100% improve on especially if I plan on building larger scale applications.  
 And Enums make your life easier so learn it.
---

## Future Improvements

- Continue improving and searching for ways to make my code less repetetive and shorter.
- Keep practicing my technical skills and completing the MVP before I start decorating.
- Better time managment.
---

## Author

**[Yahir Bahena]**
[NYC App Dev] · [Section 6]
 