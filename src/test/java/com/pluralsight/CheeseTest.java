package com.pluralsight;

import com.pluralsight.models.toppings.Cheese;
import com.pluralsight.models.toppings.Topping;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CheeseTest {
    @Test
    public void getTotal_CheeseToppingPizzaSize16NoExtra_TotalIsTwoTwentyFive(){
        Topping mozzarella = new Cheese("mozzarella", false);
        BigDecimal expected = new BigDecimal("2.25");

        assertEquals(expected, mozzarella.getTotal(16));
    }

    @Test
    public void getTotal_CheeseToppingPizzaSize8Extra_TotalIsOneZeroFive(){
        Topping ricotta = new Cheese("ricotta",true);
        BigDecimal expected = new BigDecimal("1.05");

        assertEquals(expected, ricotta.getTotal(8));
    }

}