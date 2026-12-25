// Q317: Palindrome a Number by method : return type boolean , two parameters (variant 3)
// Topic: Methods

public class Q317 {

    public static boolean isPalindrome3(int number, int reverse) {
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
        // boolean result = (number == reverse);
        return (number == reverse) ? (true) : (false);

    }

    public static void main(String[] args) {
        int number = 34567;
        int reverse = 0;
        boolean result3 = isPalindrome3(number, reverse);
        if (result3) {
            System.out.println("Palindrome Number");

        } else {
            System.out.println("Not a Plaindrome Number");
    }
}
