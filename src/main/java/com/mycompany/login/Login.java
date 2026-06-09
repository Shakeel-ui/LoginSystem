/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.login;

/**
 *
 * @author ShakeelSwartz
 */
import java.util.Scanner; 
import java.util.regex.Pattern; 

public class Login { 
    
    public String username; 
    public String password; 
    public String phoneNumber; 
    public String firstName; 
    public String lastName; 
      
    //========== Unit Tests ==============
    public void setUsername(String username) {
        this.username = username;
    } 
    public void setPassword(String password) { 
    this.password = password;
} 
    public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber; 
}
    
    Scanner input = new Scanner(System.in); 

    // ================= USERNAME ================= 

    public boolean checkUserName() { 
   //validate the username
        return username.contains("_") && username.length() <= 5; 

    } 

    public String registerUsername() { 

        if (checkUserName()) { 

            return "Username successfully captured."; 

        } else { 
       
            return "Username is not correctly formatted; please ensure that your username contains an "
                    + "underscore and is no more than five characters in length."; 
          
        } 
    } 

    // ================= PASSWORD ================= 

    public boolean checkPasswordComplexity() { 
  // Password should have at least one capital letter,at least one number,and a special character,>= 8 characters, 
        String regex = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[^a-zA-Z0-9]).{8,}$"; 
        
        return Pattern.matches(regex, password); 

    } 
    
    public String registerPassword() { 

        if (checkPasswordComplexity()) { 

            return "Password successfully captured."; 
        } 
        else { 
            return "Password is not correctly formatted; please ensure that the password contains at least eight "
                  + "characters,a capital letter, a number, and a special character."; 
        } 
    } 
    
  
    // ================= PHONE ================= 

    public boolean checkCellPhoneNumber() { 
         // Phone number starts with +27 followed by 9 digits
        String regex = "^\\+27\\d{1,9}$"; 

        return Pattern.matches(regex, phoneNumber); 

    } 

    public String registerCellPhoneNumber() { 

        if (checkCellPhoneNumber()) { 

            return "Cell phone number successfully added."; 

        }
        else { 

            return "Cell phone number incorrectly formatted or does not contain international code."; 

        } 
    } 
 

    // ================= REGISTER USER ================= 

    public void registerUser() { 
        
        System.out.print("Enter first name: "); 
        firstName = input.nextLine(); 
        
        System.out.print("Enter last name: "); 
        lastName = input.nextLine(); 
        
        System.out.print("Enter username: "); 
        username = input.nextLine(); 
        System.out.println(registerUsername());
            
        System.out.print("Enter password: ");       
        password = input.nextLine();       
        System.out.println(registerPassword());  
        
        System.out.print("Enter phone number (+27...): "); 
        phoneNumber = input.nextLine(); 
        System.out.println(registerCellPhoneNumber()); 

    } 

    
    // ================= LOGIN ================= 

    public boolean loginUser(String enteredUsername, String enteredPassword) { 

        return enteredUsername.equals(username) && enteredPassword.equals(password); 

    } 
    public String returnLoginStatus(boolean status) { 

        if (status) { 

            return "Welcome " + firstName + " " + lastName + ", it is great to see you again."; 

        }
        else { 
            
            return "Username or password incorrect, please try again."; 
            
        } 
    } 
    public void login() { 

        System.out.print("\nEnter username: "); 
        String user = input.nextLine(); 
        
        System.out.print("Enter password: "); 
        String pass = input.nextLine(); 
        
        boolean status = loginUser(user, pass);
        
         if (status) {
        System.out.println(returnLoginStatus(status)); 
         }
         else{
             System.out.println("Username or password incorrect, please try again.");            
             login();
         }
    } 
    // ========== GET NAME =======
    public String getName(){
        return firstName + " " + lastName;
    }
    
    // ================= MAIN ================= 

    public static void main(String[] args) { 
        Login obj = new Login(); 
        obj.registerUser(); 
        obj.login(); 
        
     } 
} 

