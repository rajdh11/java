/*
Problem Statement: Create a CartItem class with attributes itemName, price, and quantity. Add methods to:
Add an item to the cart.
Remove an item from the cart.
Display the total cost.

*/
import java.util.Scanner;

public class cartitem{
    Scanner scan = new Scanner(System.in);
    String itemName;
    int price;
    int quantity;
    void add(){
         System.out.println("Enter the name of item");
         itemName=scan.nextLine();
         
         System.out.println("Enter the quantity  of item ");
         quantity=scan.nextInt();

         System.out.println("Enter the price of item ");
         price=scan.nextInt();
    }
    void remove(){
        itemName="";
        price=0;
        quantity = 0;
    }
    void display(){
       System.out.println(" name of item ="+itemName);
       System.out.println(" quantity  of item ="+quantity);
          System.out.println(" price of item ="+price);

    }
    public static void main (String arr[]){
          cartitem c =new cartitem();
          c.add();
          c.display();
          c.remove();
          c.display();
    }
}