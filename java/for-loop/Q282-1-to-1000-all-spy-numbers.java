// Q282: 1 to 1000 all spy numbers
// Topic: For Loop

public class Q282 {
    public static void main(String[] args) {
        for (int number = 1; number <= 1000; number++) {
            int sum = 0;
            int product = 1;
            int temp = number;
            while (temp != 0) {
                int lastdigit = temp % 10;
                sum += lastdigit;
                product *= lastdigit;
                temp /= 10;
            }
            if (sum == product) {
                System.out.print(number + " ");
            }

        }
    }
}
