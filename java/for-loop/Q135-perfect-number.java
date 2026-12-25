// Q135: Perfect number
// Topic: For Loop

public class Q135 {

    public static void main(String[] args) {
        int number = 28;
        int sum=0;
        for (int i = 1; i <=number/2; i++) {
            if (number%i==0) {
                sum+=i;

            }

        }
        if (sum==number) {
            System.out.println("perfect number");
        }
    }
}
