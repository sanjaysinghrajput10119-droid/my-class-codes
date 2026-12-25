// Q280: Harshad palindrome number from 1 to 1000
// Topic: For Loop

public class Q280 {

    public static void main(String[] args) {

        // int number = 18;
        for (int number = 1; number <= 1000; number++) {

            int temp = number;
            int digitSum = 0;
            while (temp != 0) {
                int digit = temp % 10;
                digitSum += digit;
                temp /= 10;

            }
            if (number % digitSum == 0) {
                int rev = 0;
                temp = number;
                while (temp != 0) {
                    rev = rev * 10 + temp % 10;
                    temp /= 10;
                }

                if (number == rev) {
                    System.out.print(number + " ");
                }
            }
        }
    }
}
