// Q253: Even Count of factors of a Number
// Topic: For Loop

public class Q253 {

    public static void main(String[] args) {

        int number = 100;
        int evenCount = 0;

        for (int i = 1; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                int x = number / i;
                if (i % 2 == 0) {
                    evenCount++;
                }
                if (i != x && x % 2 == 0) {
                    evenCount++;
                }
            }
        }

        System.out.println("Even Count of factors of " + number + " is : " + evenCount);
    }
}
