// Q257: Prime Number: thoda accha solution
// Topic: For Loop

public class Q257 {

    public static void main(String[] args) {
        int number = 23;
        boolean isPrime = true;
        for (int i = 2; i < number/2; i++) {
            if (number%i==0) {
                isPrime=false;

            }

        }
        if (isPrime) {
            System.out.println("It is a Prime Number");

        }else{
            System.out.println("Composite Number");
        }
    }
}
