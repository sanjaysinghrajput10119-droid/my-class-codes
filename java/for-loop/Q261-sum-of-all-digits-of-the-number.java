// Q261: Sum of all digits of the Number
// Topic: For Loop

public class Q261 {

    public static void main(String[] args) {
        int number = 78654876;
        int sum = 0;
        for (int i = number; i != 0; i /= 10) {
            int modulo = i % 10;
            sum += modulo;

        }
        System.out.println("Sum od all digits of " + number + " is: " + sum);

    }
}
