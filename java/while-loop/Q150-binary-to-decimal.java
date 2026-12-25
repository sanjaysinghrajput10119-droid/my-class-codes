// Q150: Binary to decimal
// Topic: While Loop

public class Q150 {

    public static void main(String[] args) {
        int num=001;
        int temp=num;
        int  decimalnumber=0;
        int power=0;

        while (temp!=0) {
            int lastdigit=temp%10;

            decimalnumber+=Math.powExact(2, power);
            power++;
            temp/=10;

        }
        System.out.println("decimal number is:"+decimalnumber);
    }
}
