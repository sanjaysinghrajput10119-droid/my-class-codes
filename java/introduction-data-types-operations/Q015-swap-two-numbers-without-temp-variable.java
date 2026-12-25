// Q15: Swap two numbers without temp variable
// Topic: Introduction, Data Types and Operations

public class Q015 {

    public static void main(String[] args) {
        int a= 10;
        int b= 20;

        a = a*b;
        b= a/b;
        a= a/b;
        System.out.println(a );
        System.out.println(b);
    }
}
