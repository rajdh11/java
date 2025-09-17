//Create a Person class with a copy constructor that clones another person's attributes.

import java.util.Scanner;

public class Person {
    Scanner scan=new Scanner(System.in);
    String firstname;
    String lastname;

    Person(){
        System.out.println("Enter the first name");
        firstname=scan.nextLine();
         System.out.println("Enter the last name ");
lastname=scan.nextLine();
    }
  Person(String firstname , String lastname){
    this.firstname=firstname;
    this.lastname=lastname;
  }
   Person(Person another){
             this.firstname=firstname;
             this.lastname=lastname;
  }
  
  void display(){
      System.out.println(" thefullname"+firstname+lastname);
     
  }
  

    public static void main(String[] args) {
        Person p =new Person();
        p.display();
    }
}