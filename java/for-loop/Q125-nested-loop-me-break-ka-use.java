// Q125: Nested loop me break ka use
// Topic: For Loop

public class Q125 {

    public static void main(String[] args) {
        for (int i = 1; i <=3; i++) {
            for (int j = 1; j <=3; j++) {
                if (i==2&j==2) {
                    break;

                }
                System.out.println(i+""+j);

            }

        }

    }
}
