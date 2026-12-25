// Q203: Take all the digits and find the difference of sum of the digits and tell if that difference is odd or even
// Topic: If Else

public class Q203 {

    public static void main(String[] args) {
        int number = 234578;
        int evenSum = 0;
        int oddSum = 0;

        int a = number % 10;
        if (a % 2 == 0) {
            evenSum += a;
        } else {
            oddSum += a;
        }
        number /= 10;

        int b = number % 10;
        if (b % 2 == 0) {
            evenSum += b;
        } else {
            oddSum += b;
        }
        number /= 10;

        int c = number % 10;
        if (c % 2 == 0) {
            evenSum += c;
        } else {
            oddSum += c;
        }
        number /= 10;

        int d = number % 10;
        if (d % 2 == 0) {
            evenSum += d;
        } else {
            oddSum += d;
        }
        number /= 10;

        int e = number % 10;
        if (e % 2 == 0) {
            evenSum += e;
        } else {
            oddSum += e;
        }
        number /= 10;

        int f = number % 10;
        if (f % 2 == 0) {
            evenSum += f;
        } else {
            oddSum += f;
        }
        number /= 10;

        System.out.println("Even Sum: "+evenSum);
        System.out.println("Odd Sum: "+ oddSum);

        int difference=oddSum-evenSum;
        if (difference>0) {
            System.out.println("Positive Number");

        }else if (difference==0) {
            System.out.println("Zero");

        }else{
            System.out.println("Negative Number");
        }

    }
}
