// Q259: Count number of Digits
// Topic: For Loop

public class Q259 {

    public static void main(String[] args) {
        int number = 78654876;
        int count = 0;
        for (int i = number; i != 0; i /= 10) {
            //i=78654876
            //i=7865487
            //i=786548
            //i=78654
            //i=7865
            //i=786
            //i=78
            //i=7
            count++;

        }
        System.out.println("Count of " + number + " is :" + count);
    }
}
