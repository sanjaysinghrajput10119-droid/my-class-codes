// Q50: Increment operator practice (x++ + ++x)
// Topic: Introduction, Data Types and Operations

public class Q050 {
    public static void main(String[] args) {
        int x = 10;
        int y = 20;

        System.out.println(x++ + x++);
        System.out.println(x++ + ++x);
        System.out.println(x-- + ++x);
        System.out.println(++x + y++);
        System.out.println(--y + y++);
        System.out.println(x++ + x++);
        System.out.println(y++ + y++);
        System.out.println(x + y);
        System.out.println(x++ + +7 + x++);

    }
}
