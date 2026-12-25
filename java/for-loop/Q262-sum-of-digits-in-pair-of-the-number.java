// Q262: Sum of digits in pair of the Number
// Topic: For Loop

public class Q262 {
    public static void main(String[] args) {
        int number = 78654876;
        int sum = 0;
        for (int i = number; i != 0; i /= 100) {
            int modulo = i % 100;
            sum += modulo;

        }
        System.out.println("The sum of Digits is: " + sum);
    }

}
