/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package loginmodule;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for the PayrollCalculator class.
 */
public class PayrollCalculatorTest {
    
    public PayrollCalculatorTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    // Test of getTotalSalary method, of PayrollCalculator class
    @Test
    public void testGetTotalSalary() {
        System.out.println("getTotalSalary method");
        PayrollCalculator instance = new PayrollCalculator();
        double hourlyRate = 100.0;
        double hours = 40.0;
        double overtime = 5.0;
        double expectedResult = 4750.0; // (40 x 100) + (5 x 100 x 1.5)
        double result = instance.getTotalSalary(hourlyRate, hours, overtime);
        assertEquals(expectedResult, result, 0.0);
    }

    // Test of getRegularPay method, of PayrollCalculator class
    @Test
    public void testGetRegularPay() {
        System.out.println("getRegularPay method");
        PayrollCalculator instance = new PayrollCalculator();
        instance.getTotalSalary(100.0, 40.0, 5.0);
        double expectedResult = 4000.0; // 40 x 100
        double result = instance.getRegularPay();
        assertEquals(expectedResult, result, 0.0);
    }

    // Test of getOverTimePay method, of PayrollCalculator class
    @Test
    public void testGetOverTimePay() {
        System.out.println("getOverTimePay method");
        PayrollCalculator instance = new PayrollCalculator();
        instance.getTotalSalary(100.0, 40.0, 5.0);
        double expectedResult = 750.0; // 5 x (100 x 1.5)
        double result = instance.getOverTimePay();
        assertEquals(expectedResult, result, 0.0);
    }
}
