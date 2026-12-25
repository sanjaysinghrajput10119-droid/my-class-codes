// Q58: Largest number
// Topic: If Else

public class Q058 {

    public static void main(String[] args) {
        int x = 19;
        int y = 30;
        int z = 24;

        int result = Integer.MIN_VALUE;

        if (x > y && x > z) {
            result = x;

        } else if (y > x && y > z) {
            result = y;

        } else {
            result = z;
        }
        System.out.println("the gratest no is" + result);

    }
}
