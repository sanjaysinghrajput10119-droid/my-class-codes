// Q143: 1 to 100 print, 3 aur 5 ke multiple skip (while loop)
// Topic: While Loop

public class Q143 {

    public static void main(String[] args) {
        int i=1;
        while ( i<=100) {
            if (i%3!=0 && i%5!=0) {

                System.out.println(i+  " ");

            }

        }

    }
}
