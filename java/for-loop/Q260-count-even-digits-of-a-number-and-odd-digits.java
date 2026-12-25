// Q260: Count even digits of a Number and odd digits
// Topic: For Loop

public class Q260 {

    public static void main(String[] args) {
        int number = 78654876;
        int evenCount = 0;
        int oddCount = 0;
        for (int i = number; i != 0; i /= 10) {
            if (i % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("Count of " + number + " is :" + evenCount);
        System.out.println("Count of " + number + " is :" + oddCount);
    }
}
