// Q292: Decimal to Binary
// Topic: While Loop

public class Q292 {

    public static void main(String[] args) {

        int number = 28;
        int temp = number;
        String binaryNumber = "";
        while (temp != 0) {
            int remainder = temp % 2;
            binaryNumber = remainder + binaryNumber;
            temp /= 2;

        }
        System.out.println("The Binary Number is : " + binaryNumber);
    }
}
