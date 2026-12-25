// Q274: Print all prime palindrome Number from 1 to 1000 , and if the digits sum is prime
// Topic: For Loop

public class Q274 {

    public static void main(String[] args) {

        for (int i = 1; i <= 1000; i++) {
            boolean isprime = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isprime = false;
                    break;

                }

            }
            if (i == 1) {
                isprime = false;
            }

            if (isprime) {
                int reverse = 0;
                for (int j = i; j != 0; j /= 10) {
                    int lastDigit = j % 10;
                    reverse = reverse * 10 + lastDigit;

                }
                if (reverse == i) {
                    // System.out.print(i + " ");
                    int sum = 0;
                    for (int j = i; j != 0; j /= 10) {
                        int lastDigit = j % 10;
                        sum += lastDigit;
                    }
                    boolean isprime1 = true;
                    for (int j = 2; j <= Math.sqrt(sum); j++) {
                        if (sum % j == 0) {
                            isprime1 = false;
                            break;
                        }
                    }
                    if (isprime1) {
                        System.out.print(i + " ");

                    }

                }

            }
        }
    }
}
