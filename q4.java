import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        float pi = 3.45f;
        double radius;
        System.out.println("Enter the radius");
        radius = scan.nextInt();
        double Area = pi * radius *2;
        System.out.println("Area of circle is= "+ Area);
    }
}
