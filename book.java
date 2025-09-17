//Create a Book class with attributes title, author, and price. Provide both default and parameterized constructors.

import java.util.Scanner;

public class book{
    String title ;
    String author;
    int price;
   Scanner scan = new Scanner(System.in);

    book(){
      System.out.println("Enter the title of book");
      title = scan.nextLine();
      System.out.println("Enter the name of author");
      author=scan.nextLine();
      System.out.println("Enter the price of book");
      price=scan.nextInt();
    }
    book(String title, String author,int price ){
     this.title=title;
     this.author=author;
     this.price=price;
    }
    void display(){
        System.out.println(" Title of book ="+title);
        System.out.println(" Name of author ="+author);
        System.out.println(" Price of book ="+price);
    }
    public static void main(String[] args) {
        book b =new book();
        b.display();
    }

}