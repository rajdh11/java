//Program to Track Inventory of Items
//Problem Statement: Create an Item class with attributes itemCode, itemName, and price. Add a method to display item details and calculate the total cost for a given quantity.

import java.util.Scanner;

public class Item{
    Scanner scan = new Scanner(System.in);
    int itemcode;
      int itemquantity;
     String name;
     int price;
     int totalcost;

     void input(){
        System.out.println("Enter the name of item");
        name=scan.nextLine();
        System.out.println("Enter the Item code");
        itemcode=scan.nextInt();
        
        System.out.println("Enter the quantity of item");
        itemquantity=scan.nextInt();
        System.out.println("Enter the price of item");
        price=scan.nextInt();
        
     }
     void calculate(){
            totalcost=itemquantity*price;    
     }
     void display(){
        System.out.println(" name of item"+name);
     System.out.println(" Item the code"+itemcode);
     
     System.out.println(" quantity of item"+itemquantity);
       System.out.println("price of item"+price);
       System.out.println("Total cost"+totalcost);
     }
    public static void main(String[] args) {
        Item i = new Item();
        i.input();
        i.calculate();
        i.display();
    }
}