// Q109: Find the factor of a number
// Topic: For Loop

public class Q109 {

    public static void main(String[] args) {
        int n= 120;
        for (int i = 1; i <=n; i++) {
            if (n%i==0) {
                System.out.println(i);

            }

        }
    }
}
