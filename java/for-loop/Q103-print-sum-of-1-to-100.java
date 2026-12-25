// Q103: Print sum of 1 to 100
// Topic: For Loop

public class Q103 {

    public static void main(String[] args) {
        int sum= 0;
        for (int i = 1; i<= 100; i++) {
            sum +=i ;

            System.out.println("sum in iteration"+i+"is" + sum);

        }
        System.out.println(sum);

    }
}
