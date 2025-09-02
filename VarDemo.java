public class VarDemo {
    public static void main(String[] args) {
        // Using var for local variable type inference
        var num = 10;           // inferred as int
        var name = "Rajat";     // inferred as String
        var pi = 3.14;          // inferred as double

        System.out.println("Integer value: " + num);
        System.out.println("String value: " + name);
        System.out.println("Double value: " + pi);
    }
}
