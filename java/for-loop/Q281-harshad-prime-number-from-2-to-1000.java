// Q281: Harshad prime number from 2 to 1000
// Topic: For Loop

public class Q281 {

    public static void main(String[] args) {

        // int number = 18;
        for (int number = 2; number <= 1000; number++) {

            int temp = number;
            int digitSum = 0;
            while (temp != 0) {
                int digit = temp % 10;
                digitSum += digit;
                temp /= 10;

            }
            if (number % digitSum == 0) {
                int rev = 0;
                temp = number;
                while (temp != 0) {
                    rev = rev * 10 + temp % 10;
                    temp /= 10;
                }

                if (number == rev) {
                    boolean isPrime = true;
                    for(int j  = 2; j <= number / 2 ; j++){
                        if(number % j == 0){
                            isPrime = false;
                            break;
                        }
                    }
                    if(isPrime == true){
                        System.out.println(number + " ");
                    }
                }
            }
        }
    }
}
