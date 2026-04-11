package za.ac.iie.login;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.login.Login;
import static org.junit.jupiter.api.Assertions.*; 
import org.junit.jupiter.api.Test; 

public class LoginTest { 
    // ================= USERNAME (assertEquals) ================= 
    @Test 
    public void testUsernameCorrectlyFormatted() { 

        Login obj = new Login(); 
        obj.setUsername("kyl_1"); 
        String expected = "Username successfully captured."; 
        String actual = obj.registerUsername(); 
        assertEquals(expected, actual); 

    } 

    @Test 
    public void testUsernameIncorrectlyFormatted() { 

        Login obj = new Login(); 
        obj.setUsername("kyle!!!!!!"); 
        String expected = "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length."; 
        String actual = obj.registerUsername(); 
        assertEquals(expected, actual); 

    } 

    // ================= PASSWORD (assertEquals) ================= 
    @Test 
    public void testPasswordMeetsRequirements() { 

        Login obj = new Login(); 
        obj.setPassword("Ch&Sec@ke99!"); 
        String expected = "Password successfully captured."; 
        String actual = obj.registerPassword(); 
        assertEquals(expected, actual); 

    } 
    @Test 
    public void testPasswordDoesNotMeetRequirements() { 

        Login obj = new Login(); 
        obj.setPassword("password"); 
        String expected = "Password is not correctly formatted; please ensure that the password contains at least eight "
        + "characters,a capital letter, a number, and a special character."; 
        String actual = obj.registerPassword(); 
        assertEquals(expected, actual); 

    } 
    // ================= PHONE NUMBER (assertEquals) ================= 
    @Test 
    public void testCellNumberCorrectlyFormatted() { 

        Login obj = new Login(); 
        obj.setPhoneNumber("+27838968976"); 
        String expected = "Cell phone number successfully added."; 
        String actual = obj.registerCellPhoneNumber(); 
        assertEquals(expected, actual); 

    } 
    @Test 
    public void testCellNumberIncorrectlyFormatted() { 

        Login obj = new Login(); 

        obj.setPhoneNumber("08366655"); 
        String expected = "Cell phone number incorrectly formatted or does not contain international code."; 
        String actual = obj.registerCellPhoneNumber(); 
        assertEquals(expected, actual); 

    } 

    // ================= BOOLEAN TESTS (assertTrue / assertFalse) ================= 
    @Test 
    public void testUsernameBooleanTrue() { 

        Login obj = new Login(); 
        obj.setUsername("kyl_1"); 
        assertTrue(obj.checkUserName()); 

    } 
    @Test 
    public void testUsernameBooleanFalse() { 

        Login obj = new Login(); 
        obj.setUsername("kyle!!!!!!"); 
        assertFalse(obj.checkUserName()); 

    } 
    @Test 
    public void testPasswordBooleanTrue() { 

        Login obj = new Login(); 
        obj.setPassword("Ch&Sec@ke99!"); 
        assertTrue(obj.checkPasswordComplexity()); 

    } 
    @Test 
    public void testPasswordBooleanFalse() { 

        Login obj = new Login(); 
        obj.setPassword("password"); 
        assertFalse(obj.checkPasswordComplexity()); 

    } 
    @Test 
    public void testPhoneBooleanTrue() { 

        Login obj = new Login(); 

        obj.setPhoneNumber("+27838968976"); 

        assertTrue(obj.checkCellPhoneNumber()); 

    } 
    @Test 
    public void testPhoneBooleanFalse() { 

        Login obj = new Login(); 
        obj.setPhoneNumber("08366655"); 
        assertFalse(obj.checkCellPhoneNumber()); 

    } 

    // ================= LOGIN TEST ================= 
    @Test 
    public void testLoginSuccessful() { 

        Login obj = new Login(); 
        obj.setUsername("kyl_1"); 
        obj.setPassword("Ch&Sec@ke99!"); 
        assertTrue(obj.loginUser("kyl_1", "Ch&Sec@ke99!")); 

    } 
    @Test 
    public void testLoginFailed() { 

        Login obj = new Login(); 
        obj.setUsername("kyl_1"); 
        obj.setPassword("Ch&Sec@ke99!"); 
        assertFalse(obj.loginUser("wrong", "wrong")); 

    } 

} 