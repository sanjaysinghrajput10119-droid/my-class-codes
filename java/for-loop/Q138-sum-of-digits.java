// Q138: Sum of digits
// Topic: For Loop

public class Q138 {

    public static void main(String[] args) {
        for (int j = 1; j <=1000; j++) {

        }
        int n = 1124;
        int digitsum=0;
        int digitproduct=1;

int temp=n;

            while (temp!=0) {
                int lastdigit=temp%10;
               digitsum+=lastdigit;
               digitproduct*=lastdigit;
                temp/=10;
            }
            if (digitproduct==digitsum) {
                System.out.println("spy");

            }else{
                System.out.println("not spy");
            }

        }

    }
