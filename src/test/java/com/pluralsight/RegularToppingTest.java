package com.pluralsight;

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