// Q121: Constraints is number is positive ,if difference is negetive take the ablolute
// Topic: For Loop

public class Q121 {

    public static void main(String[] args) {
        int num= 9321685;

    int evensum= 0;
    int oddsum=0;

    for (int i = num; i !=0; i/=10) {
       int modulo= i%10;
       if (modulo%2==0) {
        evensum+=modulo;

       }else{
        oddsum+=modulo;
       }

        }
        int difference = Math.abs(oddsum -evensum);
        boolean isprime = true;
        if (difference<=1) {
            isprime = false;

        }else{
            for (int i = 2; i <= difference/2; i++) {
                if (difference%i==0) {
                    isprime= false;
                    break;

                }

            }
        }
        if (isprime) {
            System.out.println("the difference is prime");

        }else{
        System.out.println("the difference is not prime");
        }

        }

    }
