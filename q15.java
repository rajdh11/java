//Write a program to calculate the square and cube of a number using the * operator.

import java.util.Scanner;

public class q15 {
    public static void main(String[] args) {
       Scanner scan = new Scanner(System.in);

        System.out.println("enter the number");
        int side = scan.nextInt();
        int square = side*side;
        int cube = side*side*side;
        System.out.println("Square is "+square);
        System.out.println("Cube is "+cube);

        
    }
}
