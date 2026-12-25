// Q315: Palindrome a Number by method : return type boolean , two parameters (variant 1)
// Topic: Methods

public class Q315 {

    public static boolean isPalindrome1(int number, int reverse) {
        // int number = 34567;
        // int reverse = 0;
        for (int i = number; i != 0; i /= 10) {
            int lastDigit = i % 10;
            reverse = reverse * 10 + lastDigit;

        }
        // if (reverse == number) {
        // System.out.println("Palindrome Number");

        // } else {
        // System.out.println("Not a Plaindrome Number");

        // }
        return reverse == number;

    }

    public static void main(String[] args) {
        int number = 34567;
        int reverse = 0;
        boolean result1 = isPalindrome1(number, reverse);
        if (result1) {
            System.out.println("Palindrome Number");

        } else {
            System.out.println("Not a Plaindrome Number");
    }
}
