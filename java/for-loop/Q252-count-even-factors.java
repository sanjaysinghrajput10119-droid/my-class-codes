// Q252: Count Even Factors
// Topic: For Loop

public class Q252 {

    public static void main(String[] args) {
        int number = 121;
        int evenCount;
        if (number % 2 == 0) {
            evenCount = 1;
        } else {
            evenCount = 0;
        }

        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                if (i % 2 == 0) {
                    evenCount++;

                }

            }

        }
        System.out.println("Even Count of factors " + number + " is: " + evenCount);
    }
}
