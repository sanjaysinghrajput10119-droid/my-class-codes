// Q320: Reverse a Number by method : return type void , two parameters
// Topic: Methods

public class Q320 {

    public static void reverseNumber(int number, int reverse) {
        // int number = 34567;
        // int reverse = 0;
        for (int i = number; i != 0; i /= 10) {
            int lastDigit = i % 10;
            reverse = reverse * 10 + lastDigit;

        }
        System.out.println("Reverse Number is : " + reverse);

    }

    public static void main(String[] args) {
        int number = 34567;
        int reverse = 0;
        reverseNumber(number, reverse);
    }
}
