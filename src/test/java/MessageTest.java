/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.logins.Message;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author ShakeelSwartz
 */
// Message tests
public class MessageTest { 

    @Test 
    public void testMessageID() { 

        Message msg = new Message(1,"+27718693002","Hi Mike, can you join us for dinner tonight?"); 
        assertTrue(msg.checkMessageID()); 

    } 

    @Test 
    public void testRecipientCorrect() { 

        Message msg = new Message(1,"+27718693002","Hello"); 
        String expected = "Cell phone number successfully captured."; 
        String actual = msg.checkRecipientCell();  
        assertEquals(expected, actual); 

    } 

    @Test 
    public void testRecipientIncorrect() { 
        Message msg = new Message(1,"08575975889", "Hello"); 
        String expected =("Cell phone number incorrectly formatted or does not contain international code."); 
        String actual =msg.checkRecipientCell();  
        assertEquals(expected, actual); 

    } 

    @Test 
    public void testMessageLengthSuccess() { 

        Message msg = new Message(1,"+27718693002","Hello"); 
        String testMessage = "Hi Mike, can you join us for dinner tonight?"; 
        String expected = "Message sent."; 
        String actual = msg.checkMessageLength();
        assertEquals(expected,actual); 

    } 

    @Test 
    public void testMessageLengthFail() { 

        String longMessage = "a".repeat(251); 
        Message msg = new Message(1,"+27718693002", longMessage);
         String expected ="Please enter a message of less than 250 characters."; 
        String actual = msg.checkMessageLength(); 
        assertEquals(expected, actual); 

    } 

    @Test 
    public void testMessageHash() { 

         Message msg = new Message(0,"+27718693002","Hi Mike, can you join us for dinner tonight"); 
       
         String hash = msg.getMessageHash(); 
         assertNotNull(hash); 
         assertEquals("00:0:HITONIGHT",hash); 

}  
    
 @Test 
    public void testSendMessageOption() { 
        
         Message msg = new Message(1,"+27718693002","Hi Mike");

        String expected = "Message successfully sent."; 
        String actual = msg.sentMessage(1); 
        assertEquals(expected, actual); 

    } 

    @Test 
    public void testDisregardMessageOption() { 

        Message msg = new Message(1,"+27718693002","Hi Mike"); 

        String expected = "Press 0 to delete message."; 
        String actual = msg.sentMessage(2); 
        assertEquals(expected, actual); 

    } 

    @Test 
    public void testStoreMessageOption() { 

        Message msg = new Message(1,"+27718693002","Hi Mike"); 
        String expected = "Message successfully stored."; 
        String actual = msg.sentMessage(3); 

        assertEquals(expected, actual); 

    } 

    @Test 
    public void testReturnTotalMessages() { 

        Message msg = new Message(2,"+27718693002","Hello"); 
        assertEquals(2, msg.returnTotalMessages()); 

    } 
}
