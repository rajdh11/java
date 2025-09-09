import java.util.Scanner;
public class q11 {





    //1. Write a program to take a user’s name and age as input and print: "Hello , you are years
//old."
public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
   System.out.println("Enter the name :");
   String n = scan.nextLine();
   System.out.println("Enter your age");
   int a =scan.nextInt();
   System.out.println("hello your name is "+n+" and your are "+a+" year old");
}
}


