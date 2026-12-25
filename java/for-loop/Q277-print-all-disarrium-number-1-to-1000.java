// Q277: Print all Disarrium Number 1 to 1000
// Topic: For Loop

public class Q277 {

    public static void main(String[] args) {
        // int number = 1634;
        for (int number = 1; number <= 1000; number++) {
            int count = 0;
            int sum = 0;
            int temp = number;

            while (temp != 0) {
                count++;
                temp /= 10;

            }
            // System.out.println(temp);
            temp = number;
            while (temp != 0) {
                int lastDigit = temp % 10;
                sum += Math.pow(lastDigit, count);
                temp /= 10;
                count--;
            }
            if (sum == number) {
                System.out.print(number + " ");

            }

        }

    }
}
