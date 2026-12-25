// Q316: Palindrome a Number by method : return type boolean , two parameters (variant 2)
// Topic: Methods

public class Q316 {

    public static boolean isPalindrome2(int number, int reverse) {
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
        boolean result = (number == reverse);
        return result;

    }

    public static void main(String[] args) {
        int number = 34567;
        int reverse = 0;
        boolean result2 = isPalindrome2(number, reverse);
        if (result2) {
            System.out.println("Palindrome Number");

        } else {
            System.out.println("Not a Plaindrome Number");
    }
}
