//Write a program to demonstrate numeric overflow in Java 
public class eighteenth {
    public static void main(String[] args) {

        byte num = 127;
        System.out.println("Before overflow: " + num);

        num = (byte) (num + 1);
        System.out.println("After overflow: " + num);
    }
}