/*
Create a Product class with:
Instance Variables: productName, price.
Class Variable: totalProducts (shared among all products).
Methods:
An instance method displayProductDetails() to display the details of a product.
A class method displayTotalProducts() to show the total number of products created.
*/

import java.util.Scanner;

public class Product {
  static  Scanner scan = new Scanner(System.in);
 static int totalProducts;
    String productName ;
    int price;
    Product(String productName,int price){
       this.productName=productName;
       this.price=price;
    
    }
    void displayProductDetails(){
        System.out.println("Name  of Product = "+productName);
        System.out.println(" Price of product = "+price);
    }
public static void main(String[] args) {
   // Product p= new Product() ;
    int n;
     Product ProductArray []=new Product[totalProducts];
     for (int i=0;i<totalProducts;i++){
        System.out.println("Enter the name  of Product ");
      String  productName=scan.nextLine();
        System.out.println("enter the price of product");
       int  price=scan.nextInt();
     }
     for(int i=0;i<totalProducts;i++){
        System.out.println("total product"+ProductArray[i]);
     }
     p.displayProductDetails();

}
}
