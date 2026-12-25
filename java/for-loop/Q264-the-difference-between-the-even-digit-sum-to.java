// Q264: The difference between the even digit sum to odd digit sum of a number
// Topic: For Loop

public class Q264 {

    public static void main(String[] args) {

        int num = 3458762;

        int evenSum = 0;
        int oddSum = 0;

        // Calculate even and odd digit sums
        for (int i = num; i != 0; i /= 10) {

            int lastDigit = i % 10;

            if (lastDigit % 2 == 0) {
                evenSum += lastDigit;
            } else {
                oddSum += lastDigit;
            }
        }

        // Calculate absolute difference
        int difference = Math.abs(evenSum - oddSum);

        // Check whether the difference is prime
        boolean isPrime = true;

        if (difference <= 1) {
            isPrime = false;
        } else {

            for (int i = 2; i <= difference / i; i++) {

                if (difference % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Display results
        System.out.println("Even Digit Sum: " + evenSum);
        System.out.println("Odd Digit Sum: " + oddSum);
        System.out.println("Difference: " + difference);

        if (isPrime) {
            System.out.println(difference + " is a Prime Number");
        } else {
            System.out.println(difference + " is not a Prime Number");
        }
    }
}
