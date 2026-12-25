// Q270: Print all palindrome from 1 to 1000
// Topic: For Loop

public class Q270 {

    public static void main(String[] args) {

        for (int i = 1; i <= 1000; i++) {
            int reverse = 0;
            for (int j = i; j != 0; j /= 10) {
                int lastDigit = j % 10;
                reverse = reverse * 10 + lastDigit;

            }
            if (reverse == i) {
                System.out.print(i + " ");

            }

        }
    }
}
