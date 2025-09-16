//Problem Statement: Write a program to create a Book class with attributes title, author, and price. Add a method to display the book details.

import java.util.Scanner;

public class bookdetail{
    Scanner Scan = new Scanner(System.in);
    String title;
    String author;
    int price;
     void input(){
    System.out.println("Enter the title of book");
      title=Scan.nextLine();
      System.out.println("Enter the author of book");
      author = Scan.nextLine();
      System.out.println("Enter the price of book");
      price=Scan.nextInt();
  }
  void display(){
    System.out.println("title of  book"+ title );
    System.out.println("Author of book"+author);
    System.out.println("Price of book"+price);
  }
  

  public static void main(String arr[]){
  bookdetail b= new bookdetail();
  b.input();
  b.display();
  }
}