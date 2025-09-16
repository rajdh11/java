/*
Program to Check Palindrome String
Problem Statement: 	Create a PalindromeChecker class with an attribute text. Add methods to:
Check if the text is a palindrome.
Display the result.
Explanation: The PalindromeChecker class holds the text attribute. The methods operate on this attribute to verify its palindrome status and display the result

*/

import java.util.Scanner;

public class Palidromechecker{
    Scanner scan = new Scanner(System.in); 
String name ="";
 String reversed="" ;
void get(){
     System.out.println("enter the name of String");
     name=scan.nextLine();
}
   void reversestring(){
       
      char[] chars = name.toCharArray();  
    for (int i = chars.length - 1; i >= 0; i--) {
            reversed = reversed + chars[i];
   
    }
           
    }
    void palidromechecker(){
              //madam
              if (reversed.equalsIgnoreCase(name)){
                System.out.println("Its is palindome");
              }
              else{
                System.out.println("Its is not Palidome");
              }
    }

    public static void main(String[] args) {
        Palidromechecker p = new Palidromechecker();
        p.get();
        p.reversestring();
        p.palidromechecker();
    }
}