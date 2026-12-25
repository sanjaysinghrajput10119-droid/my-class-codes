// Q294: Binary to Decimal
// Topic: While Loop

public class Q294 {
    public static void main(String[] args) {
        int number = 1000;
        int temp = number;
        int decimal = 0;
        int power = 0;
        while (temp != 0) {
            int lastDigit = temp % 10;
            decimal += lastDigit * Math.pow(2, power);
            power++;
            temp /= 10;

        }
        System.out.println("Decimal Number is : "+ decimal);
    }

}
