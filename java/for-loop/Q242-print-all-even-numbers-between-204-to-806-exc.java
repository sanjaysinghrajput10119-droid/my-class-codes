// Q242: Print all even numbers between 204 to 806 excluding both 204 and 806
// Topic: For Loop

public class Q242 {

    public static void main(String[] args) {
        for (int i = 205; i < 806; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");

            }

        }

    }
}
