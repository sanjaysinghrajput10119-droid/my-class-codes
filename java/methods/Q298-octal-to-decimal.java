// Q298: Octal to Decimal
// Topic: Methods

public class Q298 {
    public static void octalToDecimal() {
        int number = 1000;
        int temp = number;
        int decimal = 0;
        int power = 0;
        while (temp != 0) {
            int lastDigit = temp % 10;
            decimal += lastDigit * Math.pow(8, power);
            power++;
            temp /= 10;

        }
        System.out.println("Decimal Number is : " + decimal);

    }

    public static void main(String[] args) {
        octalToDecimal();

    }

}
