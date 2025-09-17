/*
Car Rental System: Create a CarRental class with attributes customerName, carModel, and rentalDays. 
Add constructors to initialize the rental details and calculate total cost.


*/

import java.util.Scanner;

public class RentalSystem {
    Scanner scan = new Scanner(System.in);
   String Cname;
   String Model;
   int rentalDay; 
   int totalcost;
   RentalSystem(){
    System.out.println("Enter the name of customer");
    Cname=scan.nextLine();
    System.out.println("Choice the car Model \n 1) base model \n 2) middle model \n 3) top model");
    Model=scan.nextLine();
    System.out.println("Enter the number of days car has been rental");
    rentalDay=scan.nextInt();
     
   } 
    void cost(){
    totalcost=100*rentalDay;
   }
   void display(){
    System.out.println("Name of customer="+Cname);
    System.out.println("Car model="+Model);
    System.out.println("number of days car has been rental ="+rentalDay);
    System.out.println("Total Cost of Car Repairing  ="+totalcost);
   }
  

    public static void main(String[] args) {
        RentalSystem R = new RentalSystem();
        R.cost();
        R.display();

    }
}