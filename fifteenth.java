//Write a program to show memory allocation difference between primitive and reference variables.
public class fifteenth {
    public static void main(String[] args) {
        int a = 25;
        int b = a;  
        b = 60;     

        System.out.println("Primitive variables:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        
        int[] arr1 = {1, 2, 3};
        int[] arr2 = arr1; 
        arr2[0] = 100;  

        System.out.println("\nReference variables:");
        System.out.println("arr1[0] = " + arr1[0]);
        System.out.println("arr2[0] = " + arr2[0]);
    }
}