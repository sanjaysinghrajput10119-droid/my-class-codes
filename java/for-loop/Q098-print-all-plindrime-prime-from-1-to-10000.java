// Q98: Print all plindrime prime from 1 to 10000
// Topic: For Loop

public class Q098 {

    public static void main(String[] args) {

        for (int i = 1; i <=1000; i++) {
             int reverse=0;

            for (int j =i ; j !=0; j/=10) {
                int x=  j%10;
                reverse=reverse*10+x;

                }
                if (i==reverse) {

                    boolean isprime = true;
                    for (int j = 2; j <=Math.sqrt(i); j++) {
                        if (reverse%j==0) {
                            isprime=false;
                            break;

                        }

                    }

                if (i==1) {
                    isprime=false;

                }if (isprime) {
                    int count=0;

                    for (int j = i; j !=0; j/=10) {
                        count++;

                    }
                    if (count==3) {
                        int sum = 0;

for (int j = reverse; j > 0; j /= 10) {
    sum += j % 10;
}
boolean sumPrime = true;

if (sum < 2) {
    sumPrime = false;
}

for (int j = 2; j <= Math.sqrt(sum); j++) {
    if (sum % j == 0) {
        sumPrime = false;
        break;
    }
}

if (sumPrime) {
    System.out.println(i);
}

                        }

                    }

                }

                }

            }

        }
