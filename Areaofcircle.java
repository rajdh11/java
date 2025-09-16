//Problem Statement: Write a program to create a Circle class with an attribute radius. Add methods to calculate and display the area and circumference of the circle.
// circumference of the circle
import java.util.Scanner;
// 2pi *r
public class Areaofcircle{
// area=pi * R*R
  double r;
  double pi= Math.PI;
  double area;
  double circumference;
Scanner scan = new Scanner(System.in);

  void calculate(){
  System.out.println("enter the radius of circle");
  r=scan.nextInt();
    area= pi * r*r;
    circumference=2*(pi)*r;
  }
  
  void display(){
    System.out.println("Area of circle"+area);
    System.out.println("circumference of circle"+circumference);

  }
public static void main (String arr[]){
 Areaofcircle c = new Areaofcircle();
 c.calculate();
 c.display();
}
}