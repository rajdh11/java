// Write a program to print default values of instance variables in a class.
class default1{
    public static void main(String[] args) {
        sample object = new sample();
        System.out.println("Default values of instance "+object.value);
    }
}
class sample{
    int value;
}