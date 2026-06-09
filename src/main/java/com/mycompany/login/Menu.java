
package com.mycompany.login;

import java.util.Scanner;
/**
 *
 * @author ShakeelSwartz
 */

public class Menu {
     public static void main(String[] args) { 
    Scanner input = new Scanner(System.in); 

        Login obj = new Login(); 
        Message msg = new Message(0,"","" );
        
        // LOGIN SECTION =====

        obj.registerUser(); 
        obj.login();       
        System.out.println("Welcome to QuickChat."); 

        // Options
        int option; 

        do { 

            System.out.println(""" 

                     

                    Choose an option: 

                    1. Send Messages 

                    2. Show recently sent messages 
                               
                    3. Quit

                    4. Stored Messages 

                    """); 

            option = input.nextInt(); 
            input.nextLine(); 

            switch (option) { 

                case 1: 
                    System.out.print("How many messages would you like to send? "); 
                    int total = input.nextInt(); 
                    input.nextLine(); 
 
                    for (int i = 1; i <= total; i++) { 

                        System.out.println("\nMessage " + i); 

                        System.out.print("Enter recipient number: "); 
                        String recipient = input.nextLine(); 
        
                        System.out.print("Enter message: "); 
                        String messageText = input.nextLine(); 
        
                        msg = new Message(i, recipient, messageText); 
                        System.out.println(msg.checkRecipientCell()); 
                        System.out.println(msg.checkMessageLength()); 
                        System.out.println(""" 

                               

                                Choose option: 

                                1. Send Message 

                                2. Disregard Message 

                                3. Store Message 

                                """); 
                        int choice = input.nextInt(); 
                        input.nextLine(); 
                        System.out.println(msg.sentMessage(choice));
                        System.out.println("\n" + msg.printMessages()); 
                        System.out.println("Total messages sent: " 

                                + msg.returnTotalMessages()); 

                    } 
                    break;
                case 2: 
                    System.out.println("Coming Soon."); 
                    break; 
                case 3: 
                 System.out.println("Goodbye.");
                    case 4: 
                        int storedChoice ; 
                    
               do { 

        System.out.println("\n===== STORED MESSAGES ====="); 
        System.out.println("1. Display sender and recipient"); 
        System.out.println("2. Display longest message"); 
        System.out.println("3. Search by Message ID"); 
        System.out.println("4. Search by recipient"); 
        System.out.println("5. Delete by message hash"); 
        System.out.println("6. Display report"); 
        System.out.println("7. Back"); 

        storedChoice = input.nextInt(); 
        input.nextLine(); 

        switch (storedChoice) { 
 //
            case 1: 
                String sender = obj.getName();
                System.out.println("Sender: "+ sender + "(" + obj.phoneNumber + ")");
                msg.displayStoredMessages(); 
                break; 
            case 2: 
                System.out.println(msg.displayLongestMessage()); 
                break; 
            case 3: 

                System.out.print("Enter Message ID: "); 
                String id = input.nextLine(); 
                System.out.println(msg.searchMessageID(id)); 
                break; 

            case 4: 
                System.out.print("Enter recipient number: "); 
                String recipient = input.nextLine(); 
                Message.searchRecipient(recipient);  
                break; 
            case 5: 
                System.out.print("Enter Message Hash: "); 
                String hash = input.nextLine(); 
                System.out.println(msg.deleteMessage(hash)); 
                break; 

            case 6: 
                Message.displayReport(); 
                break; 

            case 7: 
                break; 
            default: 
                System.out.println("Invalid option."); 
//
        } 

           } 
               while (storedChoice != 7); 
    break;
             
                default: 
                    System.out.println("Invalid option."); 
            } 
        } while (option != 4); 
}
}

//