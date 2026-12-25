// Q233: Print even between 1 to 100
// Topic: For Loop

public class Q233 {

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            int y=i%10;
            if (y % 2 != 1) {
                System.out.print(i + " ");

            }

        }
    }
}
