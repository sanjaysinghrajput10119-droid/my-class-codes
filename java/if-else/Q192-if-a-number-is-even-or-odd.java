// Q192: If a number is even or odd
// Topic: If Else

public class Q192 {

    public static void main(String[] args) {
        int number = 672345678;
        int y = number % 10;
        if (y % 2 != 0) {
            System.out.println("Odd Number");

        } else {
            System.out.println("Even Number");
        }

    }
}
