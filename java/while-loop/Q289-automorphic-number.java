// Q289: Automorphic Number
// Topic: While Loop

public class Q289 {

    public static void main(String[] args) {
        int num=76;
        int square=num*num;
        int temp=num;
        int digits=0;
        while (temp!=0) {
            digits++;
            temp/=10;

        }
        int modulous=(int)Math.pow(10, digits);
        int lastDigits=square%modulous;
        if (lastDigits==num) {
            System.out.println("It is automorphic");

        }else{
             System.out.println("It is not automorphic");
        }

    }
}
