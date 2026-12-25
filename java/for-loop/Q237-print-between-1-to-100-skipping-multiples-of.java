// Q237: Print between 1 to 100 skipping multiples of 3 and 5
// Topic: For Loop

public class Q237 {

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {

            if (i % 3 == 0 || i % 5 == 0) {
                continue;

            }
            System.out.print(i + " ");

        }
    }
}
