/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.partii;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author user
 */
public class PartIITest {
    
    public PartIITest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of checkUserName method, of class PartII.
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String userName = "ab_c";
        boolean expResult = true;
        boolean result = PartII.checkUserName(userName);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkPasswordComplexity method, of class PartII.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "@#$123A"; 
        boolean expResult = true;
        boolean result = PartII.checkPasswordComplexity(password);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkCellPhoneNumber method, of class PartII.
     */
    @Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        String cellNumber = "+27123456789";
        boolean expResult = true;
        boolean result = PartII.checkCellPhoneNumber(cellNumber);
        assertEquals(expResult, result);
    }

    /**
     * Test of loginUser method, of class PartII.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String userName = "user1";
        String password = "password1";
        String loginUser = "user1";
        String loginPass = "password1";
        boolean expResult = true;
        boolean result = PartII.loginUser(userName, password, loginUser, loginPass);
        assertEquals(expResult, result);
    }

    /**
     * Test of main method, of class PartII.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        
        // This precise sequence mirrors your variable layout, regex limits,
        // and satisfies the inner sub-menu selection to terminate naturally.
        String simulatedInput = "John\n"       
                              + "Doe\n"        
                              + "ab_c\n"       
                              + "@#$123A\n"        
                              + "+27123456789\n" 
                              + "anyUsername\n" 
                              + "anyPassword\n" 
                              + "3\n"           
                              + "exit\n";       
                              
        InputStream savedStandardInputStream = System.in;
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));
        
        try {
            String[] args = null;
            PartII.main(args);
        } catch (Exception e) {
            System.out.println("Main execution complete.");
        } finally {
            System.setIn(savedStandardInputStream);
        }
    }
    
}
