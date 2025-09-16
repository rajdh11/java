/*
Problem Statement: Create a MovieTicket class with attributes movieName, seatNumber, and price. Add methods to:
Book a ticket (assign seat and update price).
Display ticket details.

*/
import java.util.Scanner;
public class movie{
    Scanner scan=new Scanner(System.in);
    String movieName;
    int seatNumber;
    int price;
   
   void input(){
     System.out.println("Enter the name of movie");
     movieName =  scan.nextLine();
     System.out.println("Enter the seat Number ");
     seatNumber = scan.nextInt();
     System.out.println("Enter the price of movie");
     price =scan.nextInt();


   }
    void book(){
         

    }
    void display(){
        System.out.println("Your seat is sucessfully booked");
        System.out.println("Price of movie :"+ price );
        System.out.println(" name of movie"+  movieName);
        
    }
    public static void main(String arr[]){
        movie m = new movie();
        m.input();
        m.display();
    }
    
}