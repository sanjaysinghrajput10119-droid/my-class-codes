// Q110: Factors of a number (n/2 tak)
// Topic: For Loop

public class Q110 {

    public static void main(String[] args) {
        int n= 120;
        for (int i = 1; i <=n/2; i++) {
            if (n%i==0) {
                System.out.println(i);

            }

        }
        System.out.println(n);
    }
}
