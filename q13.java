import java.util.Scanner;
public class q13 {
 public static void main(String arr[]){
    Scanner scan = new Scanner (System.in);
     System.out.println("Enter the number");
     int a = scan.nextInt();
     if(a%2==0){
        System.out.println("NUMBER IS EVEN");
     }
     else{
        System.out.println("NUMBER IS ODD");
     }
 }
}
