import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int Fahrenheit, celsius ; 
        System.out.println("Enter the temperature in celsius");
        celsius = scan.nextInt();
        Fahrenheit = (celsius * 9/5) + 32;
        System.out.println("celsius to Fahrenheit"+Fahrenheit);
        
    }
}
