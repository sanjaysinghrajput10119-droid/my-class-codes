// Q145: Armstrong number
// Topic: While Loop

public class Q145 {

    public static void main(String[] args) {
        int num  = 154;
        int count =0;
        int sum= 0;
        int temp= num;
        while ( temp!=0) {

            count++;
            temp/=10;

        }
temp=num;

        while (temp!=0) {
int lastdigit = temp%10;

sum+=Math.powExact(lastdigit, count);

temp/=10;

        }
        if (sum==num) {
            System.out.println("armstrong");

        }else{
            System.out.println("not ");
        }
    }
}
