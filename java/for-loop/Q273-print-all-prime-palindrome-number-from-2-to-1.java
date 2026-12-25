// Q273: Print all prime palindrome Number from 2 to 1000 , and if the digits sum is prime
// Topic: For Loop

public class Q273 {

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
                    int sum = 0;
                    for (int j = i; j != 0; j /= 10) {
                        int lastDigit = j % 10;
                        sum += lastDigit;

                    }
                    boolean isPrime1 = true;
                    for (int j = 2; j <= Math.sqrt(sum); j++) {
                        if (sum % j == 0) {
                            isPrime1 = false;
                            break;

                        }

                    }
                    if (isPrime1) {
                        System.out.print(i + " ");

                    }
                }
            }
        }
    }
}
