// Write a program to demonstrate implicit and explicit type casting.
class casting{
    public static void main(String[] args) {
        int a = 1;
        double b=2; // implicit
        System.out.println(a+b);

        float c= 3.455f;
        int y = (int)c;
        System.out.println(y);// explicit

    }
}