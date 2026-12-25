// Q151: Octal number print
// Topic: While Loop

public class Q151 {

    public static void main(String[] args) {
        int num=45;
        int temp=num;
        int  octalnumber=0;
        int power=0;

        while (temp!=0) {
            int lastdigit=temp%10;

            octalnumber+=Math.powExact(8, power);
            power++;
            temp/=10;

        }
        System.out.println("decimal number is:"+octalnumber);
    }
}
