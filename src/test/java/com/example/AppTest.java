
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    public void testCalculateTotalSalary() {

        App employee = new App();

        double result = employee.calculateTotalSalary(30000, 5000);

        assertEquals(35000, result, 0.001);
    }

    @Test
    public void testZeroBonus() {

        App employee = new App();

        double result = employee.calculateTotalSalary(30000, 0);

        assertEquals(30000, result, 0.001);
    }
}
