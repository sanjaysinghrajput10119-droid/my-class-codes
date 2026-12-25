// Q120: Check whether the digit is prime or not if prime find the sum of all prime digit
// Topic: For Loop

public class Q120 {

    public static void main(String[] args) {
        int number =1248575;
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
