// Q218: Largest between 4 numbers using ternary operator
// Topic: If Else

public class Q218 {

    public static void main(String[] args) {
        int w = 9;
        int x = 8;
        int y = 10;
        int z = 1;

        int largest = (w > x) ? ((w > y) ? (w > z) ? (w) : (z) : ((y > z) ? (y) : (z)))
                : ((x > y) ? ((x > z) ? (x) : (z)) : (y > z) ? (y) : (z));
        System.out.println("The largest num is " + largest);
    }
}
