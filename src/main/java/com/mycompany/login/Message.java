package com.mycompany.login;
import java.util.ArrayList;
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
    
    private static String[] sentMessages = new String[100]; 
    private static String[] storedMessages = new String[100]; 
    private static String[] disregardedMessages = new String[100]; 
    private static String[] messageHashes = new String[100]; 
    private static String[] messageIDs = new String[100]; 
    private static int sentCount = 0; 
    private static int storedCount = 0; 
    private static int discardCount = 0;
/*
ArrayList<Message> sentMessages = new ArrayList<>(); 
ArrayList<Message> storedMessages = new ArrayList<>(); 
ArrayList<Message> discardedMessages = new ArrayList<>(); 
ArrayList<String> messageHashes = new ArrayList<>(); 
ArrayList<String> messageIDs = new ArrayList<>(); 
*/
//=========== Constructor =============

    public Message(int numMessagesSent, String recipient, String message) { 

        this.numMessagesSent = numMessagesSent; 
        this.recipient = recipient; 
        this.message = message; 

        generateMessageID(); 
        createMessageHash(); 

    } 
// Display sender and recipient of stored messages 

public static void displayStoredMessages(ArrayList<Message> storedMessages) { 

    for (Message msg : storedMessages) { 

        System.out.println("Recipient: " + msg.getRecipient()); 

        System.out.println("Message: " + msg.getMessage()); 

        System.out.println(); 

    }
}
// Longest message 

public static String getLongestMessage(ArrayList<Message> messages) { 

    String longest = ""; 

    for (Message msg : messages) { 

        if (msg.getMessage().length() > longest.length()) { 

            longest = msg.getMessage(); 

        } 
    } 
    return longest; 
}
// ========= Search by Message ID =====

public static Message searchMessageID( 

        ArrayList<Message> messages, 

        String messageID) { 

    for (Message msg : messages) { 

        if (msg.getMessageID().equals(messageID)) { 

            return msg; 

        } 
    } 

    return null; 
} 
// Search by recipient 

public static ArrayList<Message> searchRecipient( 

        ArrayList<Message> messages, 

        String recipient) { 

    ArrayList<Message> results = new ArrayList<>(); 

    for (Message msg : messages) { 

        if (msg.getRecipient().equals(recipient)) { 

            results.add(msg); 

        } 
    } 
    return results; 
}
// Delete by hash 

public static boolean deleteMessageHash( 

        ArrayList<Message> messages, 

        String hash) { 

    for (int i = 0; i < messages.size(); i++) { 

        if (messages.get(i).getMessageHash().equals(hash)) { 

            messages.remove(i); 

            return true; 

        } 
    } 

    return false; 

}
// Display report 

public static void displayReport(ArrayList<Message> messages) { 

    for (Message msg : messages) { 

        System.out.println("Message ID: " + msg.getMessageID()); 
        System.out.println("Message Hash: " + msg.getMessageHash()); 
        System.out.println("Recipient: " + msg.getRecipient()); 
        System.out.println("Message: " + msg.getMessage()); 
        System.out.println("------------------"); 

    } 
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
                return "Press 0 to delete message."; 
            case 3: 
                 storedMessages[storedCount] = message; 
                 storedCount++; 
                storeMessage();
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

public String getRecipient() { 

    return recipient; 

} 

public String getMessage() { 

    return message; 

} 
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

public void displayStoredMessages() { 

    for (int i = 0; i < storedCount; i++) { 

        System.out.println(storedMessages[i]); 

    } 

} 

public String displayLongestMessage() { 

    String longest = ""; 

    for (int i = 0; i < storedCount; i++) { 

        if (storedMessages[i] != null && storedMessages[i].length() > longest.length()) {
            longest = storedMessages[i]; 

        } 

    } 
    
    return longest; 

} 

public String searchMessageID(String id) { 

    for (int i = 0; i < sentCount; i++) { 

        if (messageIDs[i] != null && messageIDs[i].equals(id)) { 

            return sentMessages[i]; 

        } 
    } 

    return "Message ID not found."; 

} 

public String searchRecipient(String recipientNumber) { 

    String result = ""; 

    for (int i = 0; i < storedCount; i++) { 

        if (storedMessages[i] != null) { 

            result += storedMessages[i] + "\n"; 

        } 

    } 

    if (result.isEmpty()) { 

        return "No messages found."; 

    } 

    return result; 

} 

public String deleteMessage(String hash) { 

    for (int i = 0; i < sentCount; i++) { 

        if (messageHashes[i] != null && messageHashes[i].equals(hash)) { 

            String deleted = sentMessages[i]; 
            sentMessages[i] = null; 
            return "Message: \"" + deleted + "\" successfully deleted."; 

        } 

    } 

    return "Message hash not found."; 

} 
 // ========= Display Report ===========

public static void displayReport() { 
    
   System.out.println("\n===== REPORT ====="); 

    for (int i = 0; i < sentCount; i++) { 

        if (sentMessages[i] != null) { 

            System.out.println("Message ID: " + messageIDs[i]); 
            System.out.println("Message Hash: " + messageHashes[i]); 
            System.out.println("Message: " + sentMessages[i]); 
            System.out.println(); 

        } 
    } 
} 
}
