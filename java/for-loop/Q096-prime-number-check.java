// Q96: Prime number check
// Topic: For Loop

public class Q096 {

    public static void main(String[] args) {

        for (int i = 1; i <=1000; i++) {
            boolean isprime=true;
            for (int j = 2; j <=Math.sqrt(i); j++) {

                if (i%j==0) {
                    isprime=false;
                    break;
                }else{

            }

            }
            if (i==1) {
                isprime=false;
            }
            if (isprime) {
                System.out.println(i);

            }

        }
    }
}
