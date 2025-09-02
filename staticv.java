// Program to show the difference between static and instance variables
public class staticv {
   
    int instanceVar = 19;       // Instance variable (each object gets its own copy)
    static int staticVar = 21;  // Static variable (shared among all objects)

    public static void main(String[] args) {

        // Create two objects of the class
        staticv obj1 = new staticv();
        staticv obj2 = new staticv();

        // Changing instance variable for obj1 only
        obj1.instanceVar = 25;   

        // Changing static variable using obj1 (affects all objects)
        obj1.staticVar = 50;    

        // Printing values
        System.out.println("obj1: instanceVar = " + obj1.instanceVar); // 25
        System.out.println("obj1: staticVar = " + obj1.staticVar);     // 50

        System.out.println("obj2: instanceVar = " + obj2.instanceVar); // 19 (unchanged)
        System.out.println("obj2: staticVar = " + obj2.staticVar);     // 50 (changed for all)
    }
}
