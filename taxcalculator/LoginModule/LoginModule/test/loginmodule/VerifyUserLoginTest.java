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
 * Unit tests for the VerifyUserLogin class.
 * Uses the accounts stored in credentials.txt (project folder).
 */
public class VerifyUserLoginTest {
    
    public VerifyUserLoginTest() {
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

    // Test of verifyUserLoginCredentials method, valid username and password
    @Test
    public void testVerifyUserLoginCredentials() {
        System.out.println("verifyUserLoginCredentials method - valid account");
        VerifyUserLogin instance = new VerifyUserLogin();
        String inputUserName = "Administrator01";
        String inputPassword = "administrator";
        boolean expectedResult = true;
        boolean result = instance.verifyUserLoginCredentials(inputUserName, inputPassword);
        assertEquals(expectedResult, result);
    }

    // Test of verifyUserLoginCredentials method, valid username but wrong password
    @Test
    public void testVerifyUserLoginCredentialsWrongPassword() {
        System.out.println("verifyUserLoginCredentials method - wrong password");
        VerifyUserLogin instance = new VerifyUserLogin();
        String inputUserName = "Student01";
        String inputPassword = "wrongpassword";
        boolean expectedResult = false;
        boolean result = instance.verifyUserLoginCredentials(inputUserName, inputPassword);
        assertEquals(expectedResult, result);
    }

    // Test of verifyUserLoginCredentials method, account that does not exist
    @Test
    public void testVerifyUserLoginCredentialsUnknownUser() {
        System.out.println("verifyUserLoginCredentials method - unknown user");
        VerifyUserLogin instance = new VerifyUserLogin();
        String inputUserName = "Guest01";
        String inputPassword = "guestpassword";
        boolean expectedResult = false;
        boolean result = instance.verifyUserLoginCredentials(inputUserName, inputPassword);
        assertEquals(expectedResult, result);
    }
}
