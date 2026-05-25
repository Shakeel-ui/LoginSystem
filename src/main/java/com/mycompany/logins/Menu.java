/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.logins;

import java.util.Scanner;
/**
 *
 * @author ShakeelSwartz
 */

public class Menu {
     public static void main(String[] args) { 
    Scanner input = new Scanner(System.in); 

        Logins obj = new Logins(); 

        // LOGIN SECTION 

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
        
                        Message msg = new Message(i, recipient, messageText); 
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
                    break; 
                default: 
                    System.out.println("Invalid option."); 
            } 
        } while (option != 3); 
}
}
