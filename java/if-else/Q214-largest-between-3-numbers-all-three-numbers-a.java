// Q214: Largest between 3 numbers: all three numbers are distinct
// Topic: If Else

public class Q214 {

    public static void main(String[] args) {
        int x = 76;
        int y = 56;
        int z = 34;
        if (x > y) {
            // x>y
            if (x > z) {
                // x>z,y
                System.out.println("X is largest");

            } else {
                // z>x,y
                System.out.println("Z is largest");

            }

        } else {
            // y>x
            if (y > z) {
                // y>z,x
                System.out.println("Y is largest");

            } else {
                // z>y,x
                System.out.println("Z is largest");

            }

        }
    }
}
