// Q210: Largest Between two Numbers
// Topic: If Else

public class Q210 {

    public static void main(String[] args) {
        int x = -560;
        int y = -56;
        int result = Integer.MIN_VALUE;
        if (x > y) {
            // System.out.println("X is largest Number");
            result = x;

        } else if (x == y) {
            // System.out.println("The Values are equal");
            result = x;

        } else {
            // System.out.println("Y is Largest");
            result = y;
        }

        if (x != y) {
            System.out.println("The largest value is : " + result);

        } else {
            System.out.println("Both are equal");
        }

    }
}
