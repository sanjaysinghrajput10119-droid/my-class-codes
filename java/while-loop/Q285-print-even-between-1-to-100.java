// Q285: Print even between 1 to 100
// Topic: While Loop

public class Q285 {

    public static void main(String[] args) {

        int i = 1;
        while (i <= 100) {
            if (i % 2 == 0) {
                System.out.print(i + " ");

            }
            i++;

        }
    }
}
