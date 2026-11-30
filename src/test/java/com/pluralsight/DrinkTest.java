package com.pluralsight;

import com.pluralsight.models.products.Drink;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DrinkTest {
    @Test
    void getTotal_MediumDrink_TotalIs250(){
        BigDecimal expected = new BigDecimal("2.50");
        Drink cocaCola = new Drink("Coca-Cola",2,"Regular");

        assertEquals(expected, cocaCola.getTotal());
    }

}