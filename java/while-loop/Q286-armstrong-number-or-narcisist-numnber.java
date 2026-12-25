// Q286: Armstrong Number or Narcisist Numnber
// Topic: While Loop

public class Q286 {

    public static void main(String[] args) {
        int number=1634;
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
            temp/=10;
        }
        if (sum==number) {
            System.out.println("Armstrong Number");

        }else{
            System.out.println("Not a Armstrong Number");
        }
    }
}
