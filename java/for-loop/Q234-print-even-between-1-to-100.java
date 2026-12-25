// Q234: Print even between 1 to 100
// Topic: For Loop

public class Q234 {

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {

            if ((i / 2) * 2 == i) {
                System.out.print(i + " ");

            }

        }
    }
}
