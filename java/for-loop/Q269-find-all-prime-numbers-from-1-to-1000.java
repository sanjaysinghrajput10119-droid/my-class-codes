// Q269: Find all prime Numbers from 1 to 1000
// Topic: For Loop

public class Q269 {

    public static void main(String[] args) {
        for (int i = 1; i <= 1000; i++) {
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
