//Write a program to demonstrate the use of a static final variable(constant).
public class sixteenth {
    static final double PI = 3.14159;
    public static void main(String[] args) {

        int radius = 15;

        double area = PI * radius * radius;

        System.out.println("Radius of a circle : " + radius);
        System.out.println("Value of PI : " + PI);
        System.out.println("Area of the circle: " + area);

    }
}