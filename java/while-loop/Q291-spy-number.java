// Q291: Spy Number
// Topic: While Loop

public class Q291 {

    public static void main(String[] args) {
        int number = 123;
        int temp = number;
        int sum = 0;
        int product = 1;
        while (temp != 0) {
            int lastDigit = temp % 10;
            sum += lastDigit;
            product *= lastDigit;
            temp /= 10;
        }
        if (sum==product) {
            System.out.println("It is a Spy Number");
        }else{
            System.out.println("It is not a Spy Number");
        }
    }
}
