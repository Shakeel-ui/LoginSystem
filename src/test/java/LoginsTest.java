/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.logins.Logins;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author ShakeelSwartz
 */
public class LoginsTest { 
    // ================= USERNAME (assertEquals) ================= 
    @Test 
    public void testUsernameCorrectlyFormatted() { 

        Logins obj = new Logins(); 
        obj.setUsername("kyl_1"); 
        String expected = "Username successfully captured."; 
        String actual = obj.registerUsername(); 
        assertEquals(expected, actual); 

    } 

    @Test 
    public void testUsernameIncorrectlyFormatted() { 

        Logins obj = new Logins(); 
        obj.setUsername("kyle!!!!!!"); 
        String expected = "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length."; 
        String actual = obj.registerUsername(); 
        assertEquals(expected, actual); 

    } 

    // ================= PASSWORD (assertEquals) ================= 
    @Test 
    public void testPasswordMeetsRequirements() { 

        Logins obj = new Logins(); 
        obj.setPassword("Ch&Sec@ke99!"); 
        String expected = "Password successfully captured."; 
        String actual = obj.registerPassword(); 
        assertEquals(expected, actual); 

    } 
    @Test 
    public void testPasswordDoesNotMeetRequirements() { 

        Logins obj = new Logins(); 
        obj.setPassword("password"); 
        String expected = "Password is not correctly formatted; please ensure that the password contains at least eight "
        + "characters,a capital letter, a number, and a special character."; 
        String actual = obj.registerPassword(); 
        assertEquals(expected, actual); 

    } 
    // ================= PHONE NUMBER (assertEquals) ================= 
    @Test 
    public void testCellNumberCorrectlyFormatted() { 

        Logins obj = new Logins(); 
        obj.setPhoneNumber("+27838968976"); 
        String expected = "Cell phone number successfully added."; 
        String actual = obj.registerCellPhoneNumber(); 
        assertEquals(expected, actual); 

    } 
    @Test 
    public void testCellNumberIncorrectlyFormatted() { 

        Logins obj = new Logins(); 

        obj.setPhoneNumber("08366655"); 
        String expected = "Cell phone number incorrectly formatted or does not contain international code."; 
        String actual = obj.registerCellPhoneNumber(); 
        assertEquals(expected, actual); 

    } 

    // ================= BOOLEAN TESTS (assertTrue / assertFalse) ================= 
    @Test 
    public void testUsernameBooleanTrue() { 

        Logins obj = new Logins(); 
        obj.setUsername("kyl_1"); 
        assertTrue(obj.checkUserName()); 

    } 
    @Test 
    public void testUsernameBooleanFalse() { 

        Logins obj = new Logins(); 
        obj.setUsername("kyle!!!!!!"); 
        assertFalse(obj.checkUserName()); 

    } 
    @Test 
    public void testPasswordBooleanTrue() { 

        Logins obj = new Logins(); 
        obj.setPassword("Ch&Sec@ke99!"); 
        assertTrue(obj.checkPasswordComplexity()); 

    } 
    @Test 
    public void testPasswordBooleanFalse() { 

        Logins obj = new Logins(); 
        obj.setPassword("password"); 
        assertFalse(obj.checkPasswordComplexity()); 

    } 
    @Test 
    public void testPhoneBooleanTrue() { 

        Logins obj = new Logins(); 

        obj.setPhoneNumber("+27838968976"); 

        assertTrue(obj.checkCellPhoneNumber()); 

    } 
    @Test 
    public void testPhoneBooleanFalse() { 

        Logins obj = new Logins(); 
        obj.setPhoneNumber("08366655"); 
        assertFalse(obj.checkCellPhoneNumber()); 

    } 

    // ================= LOGIN TEST ================= 
    @Test 
    public void testLoginSuccessful() { 

        Logins obj = new Logins(); 
        obj.setUsername("kyl_1"); 
        obj.setPassword("Ch&Sec@ke99!"); 
        assertTrue(obj.loginUser("kyl_1", "Ch&Sec@ke99!")); 

    } 
    @Test 
    public void testLoginFailed() { 

        Logins obj = new Logins(); 
        obj.setUsername("kyl_1"); 
        obj.setPassword("Ch&Sec@ke99!"); 
        assertFalse(obj.loginUser("wrong", "wrong")); 

    } 

} 
