// Q235: Print even between 1 to 100
// Topic: For Loop

public class Q235 {

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {

            if ((i & 1) == 0) {
                System.out.print(i + " ");

            }

        }
    }
}
