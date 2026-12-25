// Q105: Print between 1 to 100 skipping multiple of 3 and 5
// Topic: For Loop

public class Q105 {

    public static void main(String[] args) {
        for (int i = 1; i <=100; i++) {

            if (i%3 !=0 && i%5!=0) {
                System.out.print(i+" ");

            }

        }
    }
}
