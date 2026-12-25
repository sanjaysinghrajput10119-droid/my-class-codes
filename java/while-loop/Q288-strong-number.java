// Q288: Strong Number
// Topic: While Loop

public class Q288 {

    public static void main(String[] args) {
        int number = 40585;
        int temp = number;
        int sum = 0;
        while (temp != 0) {
            int lastDigit = temp % 10;
            int fact = 1;
            for (int i = 1; i <= lastDigit; i++) {
                fact *= i;
            }
            sum += fact;
            temp /= 10;
        }
        if (sum==number) {
            System.out.println("Strong Number");
        }else{
            System.out.println("Not a Strong Number");
        }
    }
}
