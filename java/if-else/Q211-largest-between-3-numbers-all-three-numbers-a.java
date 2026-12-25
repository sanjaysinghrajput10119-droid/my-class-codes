// Q211: Largest between 3 numbers: all three numbers are distinct
// Topic: If Else

public class Q211 {
`
    public static void main(String[] args) {
        int x = 76;
        int y = 56;
        int z = 34;
        int result = Integer.MIN_VALUE;
        if (x > y && x > z) {
            result = x;

        } else if (y > x && y > z) {
            result = y;

        } else {
            result = z;
        }

        System.out.println("The largest Number is : " + result);

    }
}
