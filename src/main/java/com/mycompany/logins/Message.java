/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.logins;
import java.util.Random;
/**
 *
 * @author ShakeelSwartz
 */
public class Message {
    /*
    private String messageID; 
    private int numMessagesSent; 
    private String recipient; 
    private String message; 
    private String messageHash; 

    
//=========== Constructor =========== 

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

    // Check message length 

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
                return "Message successfully sent."; 
            case 2: 
                return "Press 0 to delete message."; 
            case 3: 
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
    // Getters 
    public String getMessageID() { 

        return messageID; 

    } 

    public String getMessageHash() { 

        return messageHash; 

    } 
   */ // ============= JSON File storage ==============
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

}
