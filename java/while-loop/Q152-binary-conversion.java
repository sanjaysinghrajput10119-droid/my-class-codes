// Q152: Binary conversion
// Topic: While Loop

public class Q152 {

    public static void main(String[] args) {
        int n = 1010100;
        int temp=n;
        boolean isbinary=true;

        while (temp!=0) {
            int modulo = temp%10;
            temp/=10;
            if (modulo!=0 &&modulo!=1) {
                isbinary=false;

            }

        }
        if (isbinary) {
            System.out.println("number is binary");

        }else{
            System.out.println("not binary");
        }
    }
}
