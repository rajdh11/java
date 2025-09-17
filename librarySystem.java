/*
Library Book System: Create a Book class with attributes title, author, price, and availability.
 Implement a method to borrow a book.
*/

import java.util.Scanner;

public class librarySystem {
  Scanner scan = new Scanner(System.in);
    String title;
    String author;
    int price;
    boolean availability;

      librarySystem(){
        System.out.println("Enter the title of Book");
        title=scan.nextLine();
        System.out.println("Enter the Author of book");
        author=scan.nextLine();
        System.out.println("Enter the Price of Book");
        price=scan.nextInt();
        
      }
      void display(){
        System.out.println(" title of book" + title);
        System.out.println(" Author of book"+author);
        System.out.println("Price of Book"+price);
      }

      void borrow(){
        if  (availability==true){
            System.out.println("Book has been borrwed \n");
            availability=false;
        }
        else{
            System.out.println("Book has not borrwed \n");
            availability=true;
            
        }
    }
    public static void main(String[] args) {
        librarySystem l =new librarySystem();
        l.display();;
        l.borrow();
          l.borrow();

    }
}