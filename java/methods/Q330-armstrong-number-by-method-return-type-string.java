// Q330: Armstrong Number by method : return type String , two parameters (variant 3)
// Topic: Methods

public class Q330 {

    public static String armstrongNumber5(int number, int count) {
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

        String result;
        if (sum == number) {
            result = "Armstrong Number";
            return result;

        } else {
            result = " Not Armstrong Number";
            return result;
        }

    }

    public static void main(String[] args) {
        int number = 1634;
        int count = 0;
        int sum = 0;
        String result4 = armstrongNumber5(number, count);
        System.out.println(result4);
    }
}
