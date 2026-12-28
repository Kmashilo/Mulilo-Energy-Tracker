package com.example.itmbaassignment;

import org.junit.Test;
import static org.junit.Assert.*;

public class CalculationLogicTest {

    @Test
    public void testEnergyCalculation() {
        double power = 1000.0; // 1000 Watts
        double hours = 1.0;    // 1 hour
        double tariff = 2.50;  // R 2.50 per kWh

        double dailyKWh = (power * hours) / 1000.0;
        // Adding 5% standby overhead as per Mulilo requirements
        double monthlyKWh = (dailyKWh * 30.0) * 1.05;
        double monthlyCost = monthlyKWh * tariff;

        assertEquals(1.0, dailyKWh, 0.001);
        assertEquals(31.5, monthlyKWh, 0.001); // 30 * 1.05
        assertEquals(78.75, monthlyCost, 0.001); // 31.5 * 2.5
    }

    @Test
    public void testEfficiencyRating() {
        // Test Rating A (< 1 kWh)
        double dailyKWh_A = 0.5;
        String ratingA = getRating(dailyKWh_A);
        assertEquals("A", ratingA);

        // Test Rating B (1 - 3 kWh)
        double dailyKWh_B = 2.0;
        String ratingB = getRating(dailyKWh_B);
        assertEquals("B", ratingB);

        // Test Rating C (3 - 5 kWh)
        double dailyKWh_C = 4.0;
        String ratingC = getRating(dailyKWh_C);
        assertEquals("C", ratingC);

        // Test Rating D (> 5 kWh)
        double dailyKWh_D = 6.0;
        String ratingD = getRating(dailyKWh_D);
        assertEquals("D", ratingD);
    }

    private String getRating(double dailyKWh) {
        if (dailyKWh < 1.0) return "A";
        if (dailyKWh < 3.0) return "B";
        if (dailyKWh < 5.0) return "C";
        return "D";
    }
}