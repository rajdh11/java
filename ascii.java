//Write a program to find the ASCII value of a character

import java.util.Scanner;

class ascii{
    public static void main(String[] args) {
        char a;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter any character of your choice");
        a = scan.next().charAt(0);
        System.out.println(a);
        int value=a;
        System.out.print("\n"+value);
        char d=a;
        System.out.print(d);
    }
}