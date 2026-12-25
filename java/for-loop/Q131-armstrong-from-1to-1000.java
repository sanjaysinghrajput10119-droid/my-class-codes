// Q131: Armstrong from 1to 1000
// Topic: For Loop

public class Q131 {

    public static void main(String[] args) {

        for (int i = 1; i <=1000; i++) {
 int count =0;
        int sum=0;
            for (int j = i; j!=0 ;j/=10 ) {
                int lastdigit= j%10;
                count++;

                sum+=Math.powExact(lastdigit,count);

            }
            if (sum==i) {
                System.out.println(i);

            }

        }
    }
}
