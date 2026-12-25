// Q114: Even / odd check
// Topic: For Loop

public class Q114 {

    public static void main(String[] args) {
        int number = 100;
        int evencount=0;
        for (int i = 1; i <= Math.sqrt(number); i++) {
            if (number %i==0) {
                int x = number /i;
                if (i%2==0) {
                    evencount++;

                }
                if (x%2==0 && i !=x) {
                    evencount++;

                }

            }

        }
    }
}
