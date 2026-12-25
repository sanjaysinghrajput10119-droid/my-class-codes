// Q279: Automorphic Number between 1 to 1000
// Topic: For Loop

public class Q279 {

    public static void main(String[] args) {
        for (int number = 1; number <= 1000; number++) {
            int digits = 0;
            int square=number*number;
            int temp = number;
            while (temp != 0) {
                digits++;
                temp /= 10;
            }

            int modulo = (int) Math.pow(10, digits);
            int remainder = square % modulo;
            if (remainder == number) {
                System.out.print(number+" ");
            }

        }

    }
}
