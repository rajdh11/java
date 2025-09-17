//Write a Circle class with a radius attribute. Use constructor chaining to initialize radius with 
//default and user-provided values.

import java.util.Scanner;

public class circle {
Scanner scan= new Scanner(System.in);
double areacircle;
double radius;
double pi= 3.14f;
circle(double radius){
    this.radius=radius;
     System.out.println("Enter the radius of circle");
      radius=scan.nextDouble();
}
circle(){
this(1.0);
}
void calculate(){
    areacircle=radius*radius*pi;
}
void display(){
      System.out.println(" area of circle"+areacircle);

}
public static void main(String[] args) {
circle c1 = new circle();
        c1.calculate();
        c1.display();

        // Circle with user input radius
        circle c2 = new circle();
    
        c2.calculate();
        c2.display();

        // Circle with directly provided radius
        circle c3 = new circle(5.5);
        c3.calculate();
   
     
         c3.display();
}
}