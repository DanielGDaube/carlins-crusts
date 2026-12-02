package com.pluralsight;

import com.pluralsight.models.products.Pizza;
import com.pluralsight.models.toppings.Cheese;
import com.pluralsight.models.toppings.Meat;
import com.pluralsight.models.toppings.RegularTopping;
import com.pluralsight.models.toppings.Topping;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PizzaTest {

    @Test
    void getTotal_12InchPizzaNoToppings_TotalIs12() {
        Pizza plainPizza = new Pizza("Plain",12,"regular",false,false);
        BigDecimal expected = new BigDecimal("12.00");

        assertEquals(expected, plainPizza.getTotal());
    }

    @Test
    void getTotal_16InchPizza2RegularToppings_TotalIs1650(){
        BigDecimal expected = new BigDecimal("16.50");
        Pizza regularPizza = new Pizza("Regular",16,"regular",false,false);
        Topping mushroom = new RegularTopping("mushroom");
        Topping onion = new RegularTopping("onion");

        regularPizza.addTopping(mushroom);
        regularPizza.addTopping(onion);

        assertEquals(expected, regularPizza.getTotal());
    }

    @Test
    void getTotal_16InchPizza2Meat1Cheese_TotalIs2475(){
        BigDecimal expected = new BigDecimal("24.75");
        Pizza meatCheese = new Pizza("Meat and Cheese",16,"regular",false,false);
        Topping sausage = new Meat("sausage",false);
        Topping pepperoni = new Meat("pepperoni", false);
        Topping mozzarella = new Cheese("mozzarella", false);

        meatCheese.addTopping(sausage);
        meatCheese.addTopping(pepperoni);
        meatCheese.addTopping(mozzarella);

        assertEquals(expected, meatCheese.getTotal());
    }

    @Test
    void getTotal_16InchPizza2Meat1Cheese2Extra_TotalIs2715(){
        BigDecimal expected = new BigDecimal("27.15");
        Pizza meatCheese = new Pizza("Meat and Cheese",16,"regular",false,false);
        Topping sausage = new Meat("sausage",true);
        Topping pepperoni = new Meat("pepperoni", false);
        Topping mozzarella = new Cheese("mozzarella", true);

        meatCheese.addTopping(sausage);
        meatCheese.addTopping(pepperoni);
        meatCheese.addTopping(mozzarella);

        assertEquals(expected, meatCheese.getTotal());
    }
}