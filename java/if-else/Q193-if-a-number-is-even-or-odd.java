// Q193: If a number is even or odd
// Topic: If Else

public class Q193 {

    public static void main(String[] args) {
        int number = 672345678;
        int y = number % 10;
        if (y % 2 != 1) {
            System.out.println("Even Number");

        } else {
            System.out.println("Odd Number");
        }

    }
}
