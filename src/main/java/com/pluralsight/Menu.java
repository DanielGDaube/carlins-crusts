package com.pluralsight;

import com.pluralsight.models.products.GarlicKnots;
import com.pluralsight.models.toppings.Cheese;
import com.pluralsight.models.toppings.Meat;
import com.pluralsight.models.toppings.RegularTopping;
import com.pluralsight.models.toppings.Topping;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Stores default uncustomized menu items for easy management
public class Menu {
    // 3 private fields
    private List<Topping> premiumToppings;
    private List<Topping> regularToppings;
    private GarlicKnots garlicKnots;

    // Getters
    public List<Topping> getPremiumToppings() {return premiumToppings;}

    public List<Topping> getRegularToppings() {return regularToppings;}

    public GarlicKnots getGarlicKnots() {return garlicKnots;}

    // Constructor
    // Initializes the 2 lists and garlic knots
    public Menu() {
        this.premiumToppings = new ArrayList<>();
        this.regularToppings = new ArrayList<>();
        this.garlicKnots = new GarlicKnots("Garlic Knots");
    }

    // Adds premium toppings to the list
    public void loadPremiumToppings(){
        Meat sausage = new Meat("Sausage",false);
        Meat pepperoni = new Meat("Pepperoni",false);
        Meat ham = new Meat("Ham",false);
        Meat bacon = new Meat("Bacon",false);
        Meat chicken = new Meat("Chicken",false);
        Meat meatball = new Meat("Meatball",false);

        Cheese mozzarella = new Cheese("Mozzarella",false);
        Cheese parmesan = new Cheese("Parmesan",false);
        Cheese ricotta = new Cheese("Ricotta",false);
        Cheese goatCheese = new Cheese("Goat Cheese",false);
        Cheese feta = new Cheese("Feta",false);

        Collections.addAll(premiumToppings, sausage, pepperoni, ham, bacon, chicken, meatball,
                mozzarella, parmesan, ricotta, goatCheese, feta);

   }

    // Adds regular toppings to the list
   public void loadRegularToppings(){
       RegularTopping onions = new RegularTopping("Onions");
       RegularTopping mushrooms = new RegularTopping("Mushrooms");
       RegularTopping bellPeppers = new RegularTopping("Bell Peppers");
       RegularTopping olives = new RegularTopping("Olives");
       RegularTopping tomatoes = new RegularTopping("Tomatoes");
       RegularTopping spinach = new RegularTopping("Spinach");
       RegularTopping basil = new RegularTopping("Basil");
       RegularTopping pineapple = new RegularTopping("Pineapple");
       RegularTopping anchovies = new RegularTopping("Anchovies");

       Collections.addAll(regularToppings, onions, mushrooms, bellPeppers, olives,
               tomatoes, spinach, basil, pineapple, anchovies);
   }
}
