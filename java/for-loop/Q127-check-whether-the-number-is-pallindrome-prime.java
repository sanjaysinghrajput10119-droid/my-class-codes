// Q127: Check whether the number is pallindrome prime or not
// Topic: For Loop

public class Q127 {

    public static void main(String[] args) {

        for (int i = 1; i <=1000; i++) {
             int reverse=0;
             boolean isprime=true;
            for (int j =i ; j !=0; j/=10) {
                int x=  j%10;
                reverse=reverse*10+x;

                }
                if (i==reverse) {

                    if (i%1==0 &&i%i==0)
                        isprime=true;

                    }else{
                        isprime=false;

                }

                if (isprime) {
                    System.out.println(i);
                }
            }

        }
    }
