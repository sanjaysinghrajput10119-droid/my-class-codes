// Q139: Count factors of a number
// Topic: For Loop

public class Q139 {

    public static void main(String[] args) {
        int n=100;
        int count=0;
        for (int i = 1; i <=n; i++) {
            if (n%i==0) {
                if (n%2==0) {
                    int x = n/i;
                    System.out.println(i+" *"+x);
                    count++;
                }

            }

        }
        System.out.println(count);
    }
}
