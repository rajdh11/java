import java.util.Scanner;
public class cyclinder {
    public static void main(String arr[]){
        Scanner scan = new Scanner(System.in);
        float pi = 3.45f;
        double radius;
        System.out.println("Enter the radius");
        radius = scan.nextDouble();

   System.out.println("Enter the height");
        double height = scan.nextDouble();
         double Volume = pi * radius*2 * height;
         System.out.println("volume of cylinder"+Volume);
    }
}
