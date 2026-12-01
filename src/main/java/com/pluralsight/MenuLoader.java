package com.pluralsight;

import com.pluralsight.models.products.GarlicKnots;
import com.pluralsight.models.toppings.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Stores default uncustomized menu items for easy management
public class MenuLoader {
    // 6 private fields
    private List<Topping> premiumToppings;
    private List<Topping> regularToppings;
    private List<Topping> sauces;
    private GarlicKnots garlicKnots;

    // Plain objects for displaying prices
    private Topping meat;
    private Topping cheese;

    // Getters
    public Topping getMeat() {return meat;}

    public Topping getCheese() {return cheese;}

    public List<Topping> getPremiumToppings() {return premiumToppings;}

    public List<Topping> getRegularToppings() {return regularToppings;}

    public List<Topping> getSauces() {return sauces;}

    public GarlicKnots getGarlicKnots() {return garlicKnots;}

    // Constructor
    // Initializes the 3 lists, the 2 plain objects, and garlic knots
    public MenuLoader() {
        this.premiumToppings = new ArrayList<>();
        this.regularToppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.garlicKnots = new GarlicKnots("Garlic Knots");
        this.meat = new Meat("meat",false);
        this.cheese = new Cheese("cheese",false);
    }

    // Adds premium toppings to the list
    public void loadPremiumToppings(){
        premiumToppings.clear();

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
        regularToppings.clear();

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

   // Adds sauces to the list
    public void loadSauces(){
        sauces.clear();

        Sauce marinara = new Sauce("Marinara");
        Sauce alfredo = new Sauce("Alfredo");
        Sauce pesto = new Sauce("Pesto");
        Sauce bbq = new Sauce("Bbq");
        Sauce buffalo = new Sauce("Buffalo");
        Sauce oliveOil = new Sauce("Olive Oil");

        Collections.addAll(sauces, marinara, alfredo, pesto, bbq, buffalo, oliveOil);
    }
}
