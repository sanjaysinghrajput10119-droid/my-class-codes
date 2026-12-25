// Q310: Palindrome: loosely coupled code (method)
// Topic: Methods

public class Q310 {
    public static int reverseNumber(int number, int reverse) {

        for (int i = number; i != 0; i /= 10) {
            int lastDigit = i % 10;
            reverse = reverse * 10 + lastDigit;

        }
        return reverse;

    }

    public static boolean isPalindrome(int number, int reverse) {
        int result = reverseNumber(number, reverse);
        return result == number;

    }

    public static void main(String[] args) {
        int number = 876543;
        int reverse = 0;

        boolean isPalindrome = isPalindrome(number, reverse);
        if (isPalindrome) {
            System.out.println("Palindrome Number");

        } else {
            System.out.println("Not a Palindrome Number");
        }

    }
}
