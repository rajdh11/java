import java.util.Scanner;
public class q12 {
    public static void main(String arr[]){
        /* Take two numbers as input and print their sum, difference, product, and quotient. */
       Scanner scan=new Scanner (System.in);
       System.out.println("Enter the First number");
       int a = scan.nextInt();
       System.out.println("Enter the second number");
       int b = scan.nextInt();
       System.out.println(" sum of two number "+(a+b));
        System.out.println(" substraction  of two number "+(a-b));
         System.out.println(" multiply of two number "+(a*b));
          System.out.println(" Division of two number "+(a/b));
    }
}
