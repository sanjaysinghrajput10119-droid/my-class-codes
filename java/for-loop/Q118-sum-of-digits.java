// Q118: Sum of digits
// Topic: For Loop

public class Q118 {

    public static void main(String[] args) {
        int number =78654876;
        int sum =0;
        for (int i = number; i !=0; i/=10) {
            int modulo = i%10;
            sum+=modulo;

        }
        System.out.println("the sum of digits is :" + sum);
    }
}
