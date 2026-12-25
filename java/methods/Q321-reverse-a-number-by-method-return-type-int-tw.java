// Q321: Reverse a Number by method : return type int , two parameters
// Topic: Methods

public class Q321 {

    public static int reverseNumber1(int number, int reverse) {
        // int number = 34567;
        // int reverse = 0;
        for (int i = number; i != 0; i /= 10) {
            int lastDigit = i % 10;
            reverse = reverse * 10 + lastDigit;

        }
        // System.out.println("Reverse Number is : " + reverse);
        return reverse;

    }

    public static void main(String[] args) {
        int number = 34567;
        int reverse = 0;
        int result = reverseNumber1(number, reverse);
        System.out.println("Reverse Number is : " + result);
    }
}
