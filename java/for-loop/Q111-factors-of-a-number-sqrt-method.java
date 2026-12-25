// Q111: Factors of a number (sqrt method)
// Topic: For Loop

public class Q111 {

    public static void main(String[] args) {
        int n=100;
        for (int i = 1; i<=Math.sqrt(n); i++) {
            if (n%i==0) {
                int x= n/i;
                System.out.println(i+" * "+x);

            }

        }
    }
}
