public class promotion {
    public static void main(String[] args) {
        // Write a program to demonstrate type promotion in arithmetic operations.
        byte b = 10;
        short s = 20;
        int i = 30;
        float f = 12.5f;
        double d = 5.5;
         int result1 = b + s;
        System.out.println("byte + short (promoted to int): " + result1);

        // int + float → promoted to float
        float result2 = i + f;
        System.out.println("int + float (promoted to float): " + result2);

        // float + double → promoted to double
        double result3 = f + d;
        System.out.println("float + double (promoted to double): " + result3);

        // byte + int + double → promoted step by step → double
        double result4 = b + i + d;
        System.out.println("byte + int + double (final promoted to double): " + result4);

    }
    
}
