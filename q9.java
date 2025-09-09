import java.util.Scanner;

public class q9{
    public static void main(String[] args) {
         Scanner scan =new Scanner(System.in);
          System.out.println("Enter the First number");
        int x = scan.nextInt();
        System.out.println("Enter the Second number");
        int y = scan.nextInt();
        System.out.println("Enter the third number");
        int z = scan.nextInt();
         int avg = x+y+z/3;
         System.out.println("Average of number = "+avg);
}}