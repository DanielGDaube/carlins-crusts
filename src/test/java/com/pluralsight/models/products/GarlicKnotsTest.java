package com.pluralsight.models.products;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class GarlicKnotsTest {
    @Test
    void getTotal_GarlicKnots_TotalIs150(){
        BigDecimal expected = new BigDecimal("1.50");
        GarlicKnots garlicKnots = new GarlicKnots("Garlic Knots");

        assertEquals(expected, garlicKnots.getTotal());
    }

}