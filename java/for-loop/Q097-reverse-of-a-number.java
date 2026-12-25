// Q97: Reverse of a number
// Topic: For Loop

public class Q097 {

    public static void main(String[] args) {

        for (int i = 1; i <=1000; i++) {
             int reverse=0;
            for (int j =i ; j !=0; j/=10) {
                int x=  j%10;
                reverse=reverse*10+x;

                }
                if (i==reverse) {
                    System.out.println(i);

                }

            }

        }
    }
