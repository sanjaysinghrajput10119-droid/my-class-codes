// Q128: Palindrome check
// Topic: For Loop

public class Q128 {

    public static void main(String[] args) {
        for (int i = 1; i <=1000; i++) {
            int reverse =0;
            for (int j = i; j !=0; j/=10) {
                int lastdigit = j%10;
                reverse=reverse*10+lastdigit;

            }
            if (reverse==i) {//pallindrome

            }

                boolean isprime=true;
                for (int j = 2; j <=Math.sqrt(i); j++) {
                    if (i%j==0) {
                        isprime=false;
                    break;
                    }

                    }
                    if (i==1) {
                        isprime= false;

                    }
                    if (reverse==i) { //palindrome prime
                         boolean sumprime=true;
                    for (int j = i; j !=0; j/=10) {
                      int  modulo= i%10;
                      int sum=0;
                      sum+=modulo;

                      if (i%sum==0) {
                        sumprime=false;
                    }

                      }
   System.out.println(i);

                    }

                }

            }
        }
