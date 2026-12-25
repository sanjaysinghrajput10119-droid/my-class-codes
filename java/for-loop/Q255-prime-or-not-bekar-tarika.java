// Q255: Prime or not: bekar tarika
// Topic: For Loop

public class Q255 {

    public static void main(String[] args) {
        int num = 100;
        int count = 2;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                int x = num / i;
                if (x != i) {
                    count += 2;

                } else {
                    count++;
                }

            }

        }
        System.out.println(count);
        if (count <= 2) {
            System.out.println("Prime");

        } else {
            System.out.println("Composite");
        }

    }
}
