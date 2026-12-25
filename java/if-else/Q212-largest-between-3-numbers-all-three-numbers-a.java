// Q212: Largest between 3 numbers: all three numbers are distinct
// Topic: If Else

public class Q212 {

    public static void main(String[] args) {
        int x = 76;
        int y = 56;
        int z = 34;
        int largest = x;
        if (y > largest) {
            largest = y;

        }
        if (z > largest) {
            largest = z;

        }
        System.out.println("The Largest Number is : " + largest);

    }
}
