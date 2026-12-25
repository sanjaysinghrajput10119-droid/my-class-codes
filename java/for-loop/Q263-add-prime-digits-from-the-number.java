// Q263: Add prime digits from the number
// Topic: For Loop

public class Q263 {
    public static void main(String[] args) {
        int number = 78654876;
        int sum = 0;
        for (int i = number; i != 0; i /= 10) {
            int modulo = i % 10;
            boolean isPrime = true;
            for (int j = 2; j < modulo; j++) {
                if (modulo % j == 0) {
                    isPrime = false;
                    break;

                }

            }
            if (isPrime) {
                sum += modulo;

            }

        }
        System.out.println("The Sum is : " + sum);
    }

}
