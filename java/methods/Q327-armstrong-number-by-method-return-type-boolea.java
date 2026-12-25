// Q327: Armstrong Number by method : return type boolean , two parameters (variant 2)
// Topic: Methods

public class Q327 {

    public static boolean armstrongNumber2(int number, int count) {
        // int number = 1634;
        // int count = 0;
        int sum = 0;
        int temp = number;

        while (temp != 0) {
            count++;
            temp /= 10;

        }
        temp = number;
        while (temp != 0) {
            int lastDigit = temp % 10;
            int power = (int) Math.pow(lastDigit, count);
            sum += power;
            temp /= 10;
        }
        // if (sum == number) {
        // System.out.println("Armstrong Number");

        // } else {
        // System.out.println("Not a Armstrong Number");
        // }

        // return sum == number;
        if (sum == number) {
            return true;

        } else {
            return false;
        }

    }

    public static void main(String[] args) {
        int number = 1634;
        int count = 0;
        int sum = 0;
        boolean result1 = armstrongNumber2(number, count);
        System.out.println("The Number is Armstrong ? : " + result1);
    }
}
