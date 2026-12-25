// Q108: Find the factorial of a number
// Topic: For Loop

public class Q108 {

    public static void main(String[] args) {
        int fact =1;
        int n= 6;

        for (int i = 1; i <=n; i++) {

            fact*=i;

        }
        System.out.println(fact);
    }
}
