/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package TestLoginAndRegisteration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import prog5121.poeregisterationandloginfeature.LogInClass;

/**
 *
 * @author User
 */
public class TestPoe {
    
    @Test
    public void testCheckUserNameButPass(){
        assertEquals(true,LogInClass.checkUserName("kyl_1"), "Username successfully captured");
    }
    @Test
    public void testCheckUserNameButFail(){
        assertEquals(false,LogInClass.checkUserName("kyle!!!!!!!"), "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length");
    }
    @Test
    public void testCheckPasswordComplexityButPass(){
        assertEquals(true,LogInClass.checkPasswordComplexity("Ch&&sec@ke99!"), "Password successfully captured");
    }
    @Test
    public void testCheckPasswordComplexityButFail(){
        assertEquals(false,LogInClass.checkPasswordComplexity("password"), "Password is not correctly formatted; please ensure that your password contains at least eight characters, a capital letter, a number, and a special character.");
    }
    @Test
    public void testCheckCellPhoneNumberButPass(){
        assertEquals(true,LogInClass.checkCellPhoneNumber("+27838968976"), "Cell number successfully captured");
    }
    @Test
    public void testCheckCellPhoneNumberButFail(){
        assertEquals(false,LogInClass.checkCellPhoneNumber("08966553"), "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.");
    }
    
    @Test
    public void testCheckUsernameButPass(){
        assertTrue(LogInClass.checkUserName("kyl_1"), "Username successfully captured.");
    }
    @Test
    public void testCheckUsernameButFail(){
        assertFalse(LogInClass.checkUserName("kyle!!!!!!!"), "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length");
    }
    @Test
    public void testCheckPasswordComplexityButPas(){
        assertTrue(LogInClass.checkPasswordComplexity("Ch&&sec@ke99!"), "Password successfully captured");
    }
    @Test
    public void testCheckPasswordComplexityButFails(){
        assertFalse(LogInClass.checkPasswordComplexity("password"), "Password is not correctly formatted; please ensure that your password contains at least eight characters, a capital letter, a number, and a special character.");
    }
    @Test
    public void testCheckPhoneNumberButPass(){
        assertTrue(LogInClass.checkCellPhoneNumber("+27838968976"), "Cell number successfully captured");
    }
     @Test
    public void testCheckPhoneNumberButFail(){
        assertFalse(LogInClass.checkCellPhoneNumber("08966553"), "Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.");
    }
   
    
 
}
