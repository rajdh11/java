import java.util.Scanner;

public class q14 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
         System.out.println("Enter the First number");
       int a = scan.nextInt();
       System.out.println("Enter the second number");
       int b = scan.nextInt();
       if(a>b){
        System.out.println("First number is greater");
       }
       else{
        System.out.println("Second Number is Greater");
       }
    }
}
