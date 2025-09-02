// print the duplicate using array
import java.util.Scanner;
public class duplicate{
    public static void main(String arr[]){
        Scanner scan= new Scanner (System.in);
        System.out.println("Enter the size");
     int n=scan.nextInt();
      int ar[]=new int [n];
        for (int i=0;i<n;i++){
          ar[i]=scan.nextInt();
        }

        for (int j=0;j<n;j++){
            System.out.println(ar[n]);
        }
    }
}