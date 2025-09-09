import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
      Scanner scan =new Scanner(System.in);
      System.out.println("Enter the Principal");
        float Principal = scan.nextFloat();
        System.out.println("Enter the Rate");
        float Rate = scan.nextFloat();
        System.out.println("Enter the Time");
        float Time = scan.nextFloat();


         float simpleInterest = (Principal * Rate * Time) / 100;
         System.out.println("simpleinterset is ="+ simpleInterest);
        
    }
}
