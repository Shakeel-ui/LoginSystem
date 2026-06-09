package com.mycompany.login;
import java.util.Random;

/**
 *
 * @author ShakeelSwartz
 */
public class Message {
    
    private String messageID; 
    private int numMessagesSent; 
    private String recipient; 
    private String message; 
    private String messageHash; 
    private String status;
    // ====== Array Declarations =======
    
    private static String[] sentMessages = new String[100]; 
    private static String[] storedMessages = new String[100]; 
    private static String[] disregardedMessages = new String[100]; 
    private static String[] messageHashes = new String[100]; 
    private static String[] messageIDs = new String[100]; 
    private static String[] recipients = new String[100]; 
    private static int sentCount = 0; 
    private static int storedCount = 0; 
    private static int discardCount = 0;

//=========== Constructor =============

    public Message(int numMessagesSent, String recipient, String message) { 

        this.numMessagesSent = numMessagesSent; 
        this.recipient = recipient; 
        this.message = message; 

        generateMessageID(); 
        createMessageHash(); 

    } 

    private void generateMessageID() { 

        Random random = new Random(); 
        long number = 1000000000L + (long)(random.nextDouble() * 9000000000L); 
        messageID = String.valueOf(number); 

    } 

    public boolean checkMessageID() { 

        return messageID.length() <= 10; 

    } 

    public String checkRecipientCell() { 

        if (recipient.matches("^\\+27\\d{9}$")) { 
            
            return "Cell phone number successfully captured."; 

        } else { 

          return "Cell phone number incorrectly formatted or does not contain international code."; 

        } 
    } 

    public String createMessageHash() { 

        String[] words = message.split(" "); 
        String firstWord = words[0]; 
        String lastWord = words[words.length - 1]; 

        messageHash = messageID.substring(0, 2) 

                + ":" + numMessagesSent 
                + ":" + firstWord.toUpperCase() 
                + lastWord.toUpperCase(); 

        return messageHash; 

    } 

    // Checks message length 

    public String checkMessageLength() { 

        if (message.length() <= 250) { 

            return "Message sent."; 

        } else { 

            return "Please enter a message of less than 250 characters."; 

        } 
    } 

    // Send / Store / Discard 

    public String sentMessage(int choice) { 

    switch (choice) { 
        case 1: 
            sentMessages[sentCount] = message; 
            messageHashes[sentCount] = messageHash; 
            messageIDs[sentCount] = messageID; 
            sentCount++; 
            return "Message successfully sent."; 
        case 2: 
            disregardedMessages[discardCount] = message; 
            discardCount++; 
            return "Press 0 to delete the message."; 
        case 3: 
            messageIDs[storedCount] = messageID;            
            messageHashes[storedCount] = messageHash;            
            storedMessages[storedCount] = message; 
            recipients[storedCount] = recipient; 
            storedCount++; 
    return "Message successfully stored."; 
        default: 
            return "Invalid option."; 

    } 
} 

    // Print message details 

    public String printMessages() { 

        return "Message ID: " + messageID 
                + "\nMessage Hash: " + messageHash 
                + "\nRecipient: " + recipient 
                + "\nMessage: " + message; 

    } 

    // Return total messages sent 

    public int returnTotalMessages() { 

 return numMessagesSent; 

    } 
    //  Getters 
    public String getMessageID() { 

        return messageID; 

    } 

    public String getMessageHash() { 

        return messageHash; 

    } 
//
public String getRecipient() { 

    return recipient; 

} 

public String getMessage() { 

    return message; 

} 
//
  // // ============= JSON File storage ===============
public void storeMessage() { 

    try { 
        java.io.FileWriter file = 
                new java.io.FileWriter("messages.json", true); 
        
        file.write( 

                "{ \"MessageID\":\"" + messageID 
                + "\", \"Recipient\":\"" + recipient 
                + "\", \"Message\":\"" + message + "\" }\n" 
        ); 

        file.close(); 

    } catch (Exception e) { 

        System.out.println("Error storing message."); 
    } 

}
// ===== Displays the Sender and Recipient of all stored message =======
public void displayStoredMessages() { 
    for (int i = 0; i < storedCount; i++) { 

        System.out.println("Recipient: " + recipients[i]); 
        System.out.println("Message: " + storedMessages[i]); 
        System.out.println(); 

    } 
    } 

// ====== Displays the longest message =======
public String displayLongestMessage() { 

    String longest = ""; 
    
    for (int i = 0; i < storedCount; i++) { 

        if (storedMessages[i] != null && storedMessages[i].length() > longest.length()) {
            longest = storedMessages[i]; 

        } 
    } 
    return longest; 
} 
// ======== search for messageID ========
public String searchMessageID(String id) { 

 for (int i = 0; i < storedCount; i++) { 

        if (messageIDs[i] != null && messageIDs[i].equals(id)) { 
            return storedMessages[i]; 
        } 
    } 

    return "Message ID not found."; 
} 

// ====== Seearch for recipient ======
public static void searchRecipient(String searchRecipient) { 

    boolean found = false; 

    for (int i = 0; i < storedCount; i++) { 

        if (recipients[i].equals(searchRecipient)) { 

            System.out.println("Recipient: " + recipients[i]); 
            System.out.println("Message: " + storedMessages[i]); 
            System.out.println(); 
            found = true; 

        } 

    } 
    if (!found) { 
        System.out.println("No messages found for this recipient."); 
    } 
} 

// ======== Delete =========

public String deleteMessage(String hash) { 

for (int i = 0; i < storedCount; i++) { 

        if (messageHashes[i] != null && messageHashes[i].equals(hash)) { 
            
            String deleted = storedMessages[i]; 
            storedMessages[i] = null; 
            messageHashes[i] = null; 
            messageIDs[i] = null; 
            recipients[i] = null; 
            return "Message successfully deleted."; 

        } 
    } 
    return "Message hash not found."; 
} 
 // ========= Display Report ===========

public static void displayReport() { 
    
 System.out.println("===== STORED MESSAGE REPORT ====="); 

    for (int i = 0; i < storedCount; i++) { 

        if (storedMessages[i] != null) { 

            System.out.println("Message ID: " + messageIDs[i]); 
            System.out.println("Message Hash: " + messageHashes[i]); 
            System.out.println("Recipient: " + recipients[i]); 
            System.out.println("Message: " + storedMessages[i]); 
            System.out.println("-------------------------"); 
        } 
    }  
}
}
