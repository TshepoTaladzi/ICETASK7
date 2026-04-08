/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask7;

/**
 *
 * @author tshep
 */
public class ICETASK7 {

    public static void main(String[] args) {
      String correctUsername = "Admin"; 
String inputUsername = " admin "; 
inputUsername = inputUsername.trim();
String email = "studentgmail.com"; 
if(correctUsername.equalsIgnoreCase(inputUsername)){ 
System.out.println("Login successful"); 
}else{ 
System.out.println("Login failed"); 
} 
if(email.contains("@") && email.contains(".")){ 
System.out.println("Valid email"); 
}else{ 
System.out.println("Invalid email"); 
}
    }
}
