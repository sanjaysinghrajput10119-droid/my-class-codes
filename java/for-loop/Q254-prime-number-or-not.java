// Q254: Prime Number or Not
// Topic: For Loop

public class Q254 {

    public static void main(String[] args) {

        int number = 100;
        int count = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;

            }
        }

        if (count > 2) {
            System.out.println("Composite Number");

        } else {
            System.out.println("Prime Number");

        }
    }
}
