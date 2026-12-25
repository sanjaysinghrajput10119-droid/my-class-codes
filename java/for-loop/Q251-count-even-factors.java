// Q251: Count Even Factors
// Topic: For Loop

public class Q251 {

    public static void main(String[] args) {
        int number = 120;
        int evenCount = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                if (i % 2 == 0) {
                    evenCount++;

                }

            }

        }
        System.out.println("Even Count of factors " + number + " is: " + evenCount);
    }
}
