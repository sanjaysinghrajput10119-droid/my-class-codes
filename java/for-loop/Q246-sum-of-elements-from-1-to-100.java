// Q246: Sum of elements from 1 to 100
// Topic: For Loop

public class Q246 {

    public static void main(String[] args) {
        int evenSum = 0;
        int oddSum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                evenSum += i;
            } else {
                oddSum += i;

            }

        }
        System.out.println("Even Sum : " + evenSum);
        System.out.println("Odd Sum : " + oddSum);
    }
}
