//Write a program to demonstrate autoboxing and unboxing
class autoboxing{
    public static void main(String args[]){
        int a=5;
        Integer i = new Integer(a);// autoboxing
        System.out.println(a);


      
        Integer j = new Integer(50);
          int b=j;
          System.out.println(b);
    }
}