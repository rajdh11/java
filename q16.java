import java.util.Scanner;
public class q16 {
    public static void main (String arr[]){
        Scanner scan = new Scanner (System.in);
        System.out.println("Enter the First number");
        int a = scan.nextInt();
        System.out.println("Enter the Second number");
        int b = scan.nextInt();
        System.out.println("Enter the Third number");
        int c = scan.nextInt();
         if (a >= b && a >= c) {
            System.out.println("Largest number is: " + a);
        } else if (b >= a && b >= c) {
            System.out.println("Largest number is: " + b);
        } else {
            System.out.println("Largest number is: " + c);
        }    
    }
}
