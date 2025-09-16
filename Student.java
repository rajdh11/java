/*
Problem Statement: Create a Student class with attributes name, rollNumber, and marks. Add two methods:
To calculate the grade based on the marks.
To display the student's details and grade.
*/

import java.util.Scanner;

public class Student{
    String  name;
    int  rollNumber;
    int  marks;
    char grade;
    Scanner Scan = new Scanner(System.in);
    void get(){
        System.out.println("Enter the name of Student ");
      name=Scan.nextLine();
      System.out.println("Enter the rollnumber of student ");
      rollNumber = Scan.nextInt();
      System.out.println("Enter the marks of employee");
      marks=Scan.nextInt();
    }
    void calculate() {
        switch (marks / 10) {
            case 10: // 100
            case 9:  // 90–99
                grade = 'A';
                break;
            case 8:  // 80–89
                grade = 'B';
                break;
            case 7:  // 70–79
                grade = 'C';
                break;
            case 6:  // 60–69
                grade = 'D';
                break;
            case 5:  // 50–59
                grade = 'E';
                break;
            case 4:  // 40–49
                grade = 'P';
                break;
            default: // below 40
                grade = 'F';
                break;
        }
    }
  
  
   void display(){
     System.out.println("name of Student"+name);
     System.out.println(" rollnumber of student "+rollNumber);
     System.out.println("marks of employee"+marks);
    System.out.println("Grade of student"+ grade);
   }
    public static void main(String[] args) {
       Student s =new Student();
       s.get();
       s.calculate();
       s.display();  
    }
}