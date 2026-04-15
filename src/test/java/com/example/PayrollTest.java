package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PayrollTest {

    @Test
    public void testSalary() {
        Payroll p = new Payroll();
        assertEquals(12500, p.calculateSalary(10000), 0.01);
    }
}