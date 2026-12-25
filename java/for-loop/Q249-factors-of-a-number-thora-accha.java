// Q249: Factors of a Number :thora accha
// Topic: For Loop

public class Q249 {

    public static void main(String[] args) {
        int number = 120;
        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {

                System.out.print(i + " ");

            }

        }
        System.out.println(number);
    }
}
