//Write a program to check whether a number is positive, negative, or zero.

import java.util.Scanner;

class check{
 public static void main (String arr[]){
    int num;
    Scanner scan = new Scanner(System.in);
    num = scan.nextInt();
    if(num>0){
        System.out.println(" Number is Postive");


    }
    else if(num==0){
        System.out.println("number is equal to 0");
    }

    else{
          System.out.println("number is negative");
    }
 }

}