package com.pluralsight;

import com.pluralsight.models.toppings.RegularTopping;
import com.pluralsight.models.toppings.Topping;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class RegularToppingTest {
    @Test
    public void getTotal_RegularTopping_TotalIsZero(){
        Topping mushroom = new RegularTopping("mushroom");

        assertEquals(BigDecimal.ZERO, mushroom.getTotal(8));
    }
}