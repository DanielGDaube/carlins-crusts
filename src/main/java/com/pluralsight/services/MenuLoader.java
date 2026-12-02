package com.pluralsight.services;

import com.pluralsight.models.products.GarlicKnots;
import com.pluralsight.models.products.Pizza;
import com.pluralsight.models.toppings.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Stores default uncustomized menu items and signature items for easy management
public class MenuLoader {
    // 3 Lists to store topping choices and 1 list to store signature pizzas
    // Garlic Knots are stored here because they never change
    private final List<Topping> premiumToppings;
    private final List<Topping> regularToppings;
    private final List<Topping> sauces;
    private final List<Pizza> signaturePizzas;
    private final GarlicKnots garlicKnots;

    // Plain objects for displaying prices
    private final Topping meat;
    private final Topping cheese;

    // Premium Toppings
    // Meats
    private final Meat sausage = new Meat("Sausage",false);
    private final Meat pepperoni = new Meat("Pepperoni",false);
    private final Meat ham = new Meat("Ham",false);
    private final  Meat bacon = new Meat("Bacon",false);
    private final Meat chicken = new Meat("Chicken",false);
    private final Meat meatball = new Meat("Meatball",false);

    // Cheeses
    private final Cheese mozzarella = new Cheese("Mozzarella",false);
    private final Cheese parmesan = new Cheese("Parmesan",false);
    private final Cheese ricotta = new Cheese("Ricotta",false);
    private final Cheese goatCheese = new Cheese("Goat Cheese",false);
    private final Cheese feta = new Cheese("Feta",false);

    // Regular Toppings
    private final RegularTopping onions = new RegularTopping("Onions");
    private final RegularTopping mushrooms = new RegularTopping("Mushrooms");
    private final RegularTopping bellPeppers = new RegularTopping("Bell Peppers");
    private final RegularTopping olives = new RegularTopping("Olives");
    private final RegularTopping tomatoes = new RegularTopping("Tomatoes");
    private final RegularTopping spinach = new RegularTopping("Spinach");
    private final RegularTopping basil = new RegularTopping("Basil");
    private final RegularTopping pineapple = new RegularTopping("Pineapple");
    private final RegularTopping anchovies = new RegularTopping("Anchovies");

    // Sauces
    private final Sauce marinara = new Sauce("Marinara");
    private final Sauce alfredo = new Sauce("Alfredo");
    private final Sauce pesto = new Sauce("Pesto");
    private final Sauce bbq = new Sauce("Bbq");
    private final Sauce buffalo = new Sauce("Buffalo");
    private final Sauce oliveOil = new Sauce("Olive Oil");

    // Constructor
    // Initializes the 3 lists, the 2 plain objects, and garlic knots
    public MenuLoader() {
        this.premiumToppings = new ArrayList<>();
        this.regularToppings = new ArrayList<>();
        this.sauces = new ArrayList<>();
        this.signaturePizzas = new ArrayList<>();
        this.garlicKnots = new GarlicKnots("Garlic Knots");
        this.meat = new Meat("meat",false);
        this.cheese = new Cheese("cheese",false);
    }

    // Getters
    public Topping getMeat() {return meat;}

    public Topping getCheese() {return cheese;}

    public List<Topping> getPremiumToppings() {return premiumToppings;}

    public List<Topping> getRegularToppings() {return regularToppings;}

    public List<Topping> getSauces() {return sauces;}

    public List<Pizza> getSignaturePizzas() {return signaturePizzas;}

    public GarlicKnots getGarlicKnots() {return garlicKnots;}

    // Adds premium toppings to the list
    public void loadPremiumToppings(){
        premiumToppings.clear();

        Collections.addAll(premiumToppings, sausage, pepperoni, ham, bacon, chicken, meatball,
                mozzarella, parmesan, ricotta, goatCheese, feta);

   }

    // Adds regular toppings to the list
   public void loadRegularToppings(){
        regularToppings.clear();

       Collections.addAll(regularToppings, onions, mushrooms, bellPeppers, olives,
               tomatoes, spinach, basil, pineapple, anchovies);
   }

   // Adds sauces to the list
    public void loadSauces(){
        sauces.clear();

        Collections.addAll(sauces, marinara, alfredo, pesto, bbq, buffalo, oliveOil);
    }

    // Makes signature pizzas and adds them to the list
    public void loadPizzas(){
        signaturePizzas.clear();

        Pizza margherita = new Pizza("Margherita",12,"Regular",false,true);
        margherita.addTopping(mozzarella);
        margherita.addTopping(tomatoes);
        margherita.addTopping(basil);
        margherita.addTopping(marinara);
        margherita.addTopping(oliveOil);

        Pizza veggie = new Pizza("Veggie",8,"Cauliflower",false,true);
        veggie.addTopping(mozzarella);
        veggie.addTopping(bellPeppers);
        veggie.addTopping(spinach);
        veggie.addTopping(olives);
        veggie.addTopping(onions);
        veggie.addTopping(marinara);

        Pizza buffaloChicken = new Pizza("Buffalo Chicken",12,"Regular",false,true);
        buffaloChicken.addTopping(chicken);
        buffaloChicken.addTopping(buffalo);
        buffaloChicken.addTopping(mozzarella);
        buffaloChicken.addTopping(ricotta);

        Pizza greek = new Pizza("Greek",8,"Thick",false,true);
        greek.addTopping(feta);
        greek.addTopping(olives);
        greek.addTopping(tomatoes);
        greek.addTopping(bellPeppers);
        greek.addTopping(marinara);
        greek.addTopping(oliveOil);

        Pizza masterCheese = new Pizza("Master Cheese",16,"Thick",true,true);
        masterCheese.addTopping(mozzarella);
        masterCheese.addTopping(parmesan);
        masterCheese.addTopping(ricotta);
        margherita.addTopping(goatCheese);

        Collections.addAll(signaturePizzas,margherita,veggie,buffaloChicken,greek,masterCheese);
    }
}
