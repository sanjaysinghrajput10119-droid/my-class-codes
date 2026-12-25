// Q112: Factors of a number print karna
// Topic: For Loop

public class Q112 {

    public static void main(String[] args) {
        int num = 120;
        for (int i = 1; i <=num; i++) {
            if (num%i==0 ) {
                int x=num/i;
                if (i%2==0 && x%2==0) {

                    System.out.println(i+" "+x);

                }

            }

        }
    }
}
