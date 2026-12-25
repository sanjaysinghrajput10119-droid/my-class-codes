// Q314: Palindrome a Number by method : return type void , two parameters
// Topic: Methods

public class Q314 {

    public static void isPalindrome(int number, int reverse) {
        // int number = 34567;
        // int reverse = 0;
        for (int i = number; i != 0; i /= 10) {
            int lastDigit = i % 10;
            reverse = reverse * 10 + lastDigit;

        }
        if (reverse == number) {
            System.out.println("Palindrome Number");

        } else {
            System.out.println("Not a Plaindrome Number");

        }

    }

    public static void main(String[] args) {
        int number = 34567;
        int reverse = 0;
        isPalindrome(number, reverse);
    }
}
