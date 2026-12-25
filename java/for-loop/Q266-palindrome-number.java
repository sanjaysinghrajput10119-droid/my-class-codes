// Q266: Palindrome Number
// Topic: For Loop

public class Q266 {

    public static void main(String[] args) {
        int number = 7587654;
        int reverse = 0;
        for (int i = number; i != 0; i /= 10) {
            int lastDigit = i % 10;
            reverse = reverse * 10 + lastDigit;
        }

        if (reverse == number) {
            System.out.println("Palindrome Number");

        }else{
            System.out.println("Not a Palindrome Number");
        }

    }
}
