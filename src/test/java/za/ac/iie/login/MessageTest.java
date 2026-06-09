package za.ac.iie.login;


import com.mycompany.login.Message;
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
    assertTrue(hash.endsWith(":0:HITONIGHT")); 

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

        String expected = "Press 0 to delete the message."; 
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
    
    
    
  //  Test 1 - Sent messages populated 

@Test 

public void testMessageSent() { 

 

    Message msg = new Message(1,"+27834557896", "Did you get the cake?"); 
    String expected = "Message successfully sent."; 
    String actual = msg.sentMessage(1); 
    assertEquals(expected, actual); 

} 

@Test 
public void testMessageStored() { 

    Message msg = new Message(1,"+27834557896", "Did you get the cake?"); 
    String expected = "Message successfully stored."; 
    String actual = msg.sentMessage(3); 
    assertEquals(expected, actual); 

} 

@Test 
public void testMessageDisregarded() { 

    Message msg = new Message(1,"+27834557896","Did you get the cake?"); 
    String expected = "Press 0 to delete the message."; 
    String actual = msg.sentMessage(2); 
    assertEquals(expected, actual); 

} 

@Test 
public void testLongestMessageNotEmpty() { 

    Message msg1 = new Message( 1, "+27834557896", "Short message"); 
    Message msg2 = new Message(2,"+27834557896","This is a much longer message than the previous one"); 
    msg1.sentMessage(3); 
    msg2.sentMessage(3); 
    assertFalse(msg1.displayLongestMessage().isEmpty()); 

} 

@Test 
public void testSearchInvalidMessageID() { 

    Message msg = new Message(1,"+27834557896","Hello"); 
    String expected = "Message ID not found."; 
    assertEquals(expected,msg.searchMessageID("9999999999")); 

} 

@Test 
public void testDeleteInvalidHash() { 

    Message msg = new Message(1, "+27834557896", "Hello"); 

    String expected = "Message hash not found."; 
    assertEquals( expected, msg.deleteMessage("INVALID")); 

}

}
