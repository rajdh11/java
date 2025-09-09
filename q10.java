import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
         Scanner scan =new Scanner(System.in);
        
        
        System.out.println("Enter the kilometer");
        double Kilometers = scan.nextDouble();

         double Miles = Kilometers * 0.621371;
          System.out.println(" miles ="+ Miles);
    }
}
