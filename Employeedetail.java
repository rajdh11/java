//Program to Display Employee Details
// Write a program to create an Employee class with attributes name, id, and salary. Add a method to display the details.

import java.util.Scanner;


public class Employeedetail{
     Scanner Scan = new Scanner(System.in);
       String name ;
  int id ;
  float salary;
 
     void input(){
    System.out.println("Enter the name of employee");
      name=Scan.nextLine();
      System.out.println("Enter the Id of employee");
      id = Scan.nextInt();
      System.out.println("Enter the salary of employee");
      salary=Scan.nextFloat();
  }
  void display(){
    System.out.println("Name of employee"+name);
    System.out.println("Id of employee"+id);
    System.out.println("Salary of employee"+salary);
  }
  public static void main(String arr[]){

  

Employeedetail e = new Employeedetail();

e.input();
e.display();
  

 
}
}
