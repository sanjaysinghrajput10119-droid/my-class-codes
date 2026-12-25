// Q250: Factors of a Number: best solution
// Topic: For Loop

public class Q250 {

    public static void main(String[] args) {
        int number = 120;
        System.out.println("Factors of " + number + " is :");
        for (int i = 1; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                int x = number / i;

                System.out.println(i + " * " + x);

            }

        }

    }
}
