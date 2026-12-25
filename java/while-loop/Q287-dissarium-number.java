// Q287: Dissarium Number
// Topic: While Loop

public class Q287 {

    public static void main(String[] args) {
        int number=135;
        int count=0;
        int sum=0;
        int temp=number;

        while (temp!=0) {
            count++;
            temp/=10;

        }
        temp=number;
        while (temp!=0) {
            int lastDigit=temp%10;
            int power=(int)Math.pow(lastDigit, count);
            sum+=power;
            count--;
            temp/=10;
        }
        if (sum==number) {
            System.out.println("Dissarium Number");

        }else{
            System.out.println("Not a Dissarium Number");
        }
    }
}
