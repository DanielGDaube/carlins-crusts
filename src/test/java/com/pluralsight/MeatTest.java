package com.pluralsight;

import com.pluralsight.models.toppings.Meat;
import com.pluralsight.models.toppings.Topping;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MeatTest {
    @Test
    public void getTotal_MeatToppingPizzaSizeEightNoExtra_TotalIsOne(){
        Topping sausage = new Meat("sausage",false);
        BigDecimal expected = new BigDecimal("1.00");

        assertEquals(expected, sausage.getTotal(8));
    }

    @Test
    public void getTotal_MeatToppingPizzaSize12Extra_TotalIsThree(){
        Topping sausage = new Meat("sausage",true);
        BigDecimal expected = new BigDecimal("3.00");

        assertEquals(expected, sausage.getTotal(12));
    }
}