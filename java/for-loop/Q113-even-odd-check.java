// Q113: Even / odd check
// Topic: For Loop

public class Q113 {

    public static void main(String[] args) {
        int n=100;
        int evencount;
        if (n%2==0) {
            evencount=1;

        }else{
            evencount=0;

        }
        for (int i = 1; i <=n/2; i++) {
            if (n%i==0) {
                if (i%2==0) {

                    evencount++;
                }

            }

        }
        System.out.println(evencount);
    }
}
