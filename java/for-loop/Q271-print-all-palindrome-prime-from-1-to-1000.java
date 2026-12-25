// Q271: Print all palindrome prime from 1 to 1000
// Topic: For Loop

public class Q271 {

    public static void main(String[] args) {

        for (int i = 1; i <= 1000; i++) {
            int reverse = 0;
            for (int j = i; j != 0; j /= 10) {
                int lastDigit = j % 10;
                reverse = reverse * 10 + lastDigit;

            }
            if (reverse == i) {
                boolean isPrime = true;
                for (int j = 2; j <= Math.sqrt(i); j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;

                    }

                }
                if (i == 1) {
                    isPrime = false;

                }
                if (isPrime) {
                    System.out.print(i + " ");

                }

            }

        }
    }
}
