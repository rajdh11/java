/*
Hotel Booking System: Create a HotelBooking class with attributes guestName, roomType, and nights. Use default, parameterized, and copy constructors to initialize bookings.

*/

import java.util.Scanner;

public class BookingSystem{
     Scanner scan = new Scanner (System.in);
    String guestname;
    String roomtype;
    int night;

     BookingSystem(){
        System.out.println("Enter the questname");
        guestname=scan.nextLine();
        System.out.println("Enter the roomtype");
        roomtype=scan.nextLine();
        System.out.println("Enter the night ");
        night=scan.nextInt();
     }
     BookingSystem(String guestname, String roomtype, int night){
        this.guestname=guestname;
        this.roomtype=roomtype;
        this.night=night;
     }
   public BookingSystem( BookingSystem another){
    this.guestname=guestname;
        this.roomtype=roomtype;
        this.night=night;
   }
     void display(){
        System.out.println("questname"+guestname);
         System.out.println("Roomtype"+roomtype);
          System.out.println("Enter the night"+night);
     }
     public static void main(String[] args) {
        BookingSystem b = new BookingSystem();
        b.display();
     }
}

