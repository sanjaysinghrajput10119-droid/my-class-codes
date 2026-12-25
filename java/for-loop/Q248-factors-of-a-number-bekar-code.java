// Q248: Factors of a Number: bekar code
// Topic: For Loop

public class Q248 {

    public static void main(String[] args) {
        int number = 120;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {

                System.out.print(i + " ");

            }

        }

    }
}
