
// Write a program to swap two numbers without using a third variable.

import java.util.Scanner;

public class Swap1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a;
        int b;
        System.out.println("Enter a First number");
        a = scan.nextInt();
        System.out.println("Enter a second number");
        b = scan.nextInt();
        System.out.println("A value before swap="+a);
        System.out.println("B value before swap="+b);
        a=a+b;//a=10+12=22
        b=a-b;//12-22=10
        a=a-b;   // a=22 -10=12
        System.out.println("A value After swap="+a);
        System.out.println("B value After swap="+b);

    }
    
}
