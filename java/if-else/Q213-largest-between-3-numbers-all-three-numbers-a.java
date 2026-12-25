// Q213: Largest between 3 numbers: all three numbers are distinct
// Topic: If Else

public class Q213 {

    public static void main(String[] args) {
        int x = -76;
        int y = -560;
        int z = -3445;
        int largest = Integer.MIN_VALUE;
        if (x > largest) {
            largest = x;

        }
        if (y > largest) {
            largest = y;

        }
        if (z > largest) {
            largest = z;

        }
        System.out.println("The Largest Number is : " + largest);

    }
}
