// Q217: Largest Among 3 distinct Numbers
// Topic: If Else

public class Q217 {

    public static void main(String[] args) {
        int x = 50;
        int y = 40;
        int z = 30;

        int largest = (x > y) ? ((x > z) ? (x) : (z)) : ((y > z) ? (y) : (z));
        // if (x > y) {
        // // x is larger than y
        // if (x > z) {
        // // x is larger than z and y
        // largest = x;

        // } else {
        // // z is larger than x,y
        // largest = z;
        // }

        // } else {
        // // y is larger than x
        // if (y > z) {
        // // y is larger than z,x
        // largest = y;

        // } else {
        // // z is graeter than y,x
        // largest = z;
        // }

        // }
        System.out.println("Largest Number is : " + largest);
    }
}
