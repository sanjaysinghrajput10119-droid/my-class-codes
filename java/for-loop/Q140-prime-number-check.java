// Q140: Prime number check
// Topic: For Loop

public class Q140 {

    public static void main(String[] args) {
        int number =78654876;
        int sum =0;

        for (int i = number; i !=0; i/=10) {
            int modulo = i%10;
            boolean isprime = true;

            for (int j = 2; j < modulo; j++) {
                if (modulo %j==0) {
                    isprime = false;
                    break;

                }

            }
            if (isprime) {
                sum+=modulo;
            }

            }
            System.out.println(sum);

        }

    }
