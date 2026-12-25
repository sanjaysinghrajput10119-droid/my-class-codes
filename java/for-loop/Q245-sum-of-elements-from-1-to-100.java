// Q245: Sum of elements from 1 to 100
// Topic: For Loop

public class Q245 {

    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
            //logging Statement
            System.out.println("Sum in iteration "+i+" is: "+ sum);

        }
        System.out.println("Sum of 1 to 100 numbers is : " + sum);
    }
}
