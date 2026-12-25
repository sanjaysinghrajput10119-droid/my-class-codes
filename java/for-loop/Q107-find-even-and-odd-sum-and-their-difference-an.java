// Q107: Find even and odd sum and their difference and chrck whether the difference is positive negative or zero
// Topic: For Loop

public class Q107 {

    public static void main(String[] args) {
        int evensum =0;
        int oddsum=0;
        int count =0;

            for (int j = 1; j <=100; j++) {
                if (j%2==0) {
                    evensum+=j;

                }else{
                    oddsum+=j;

                }
                int diff= oddsum - evensum;
                count++;
            }
            System.out.println(count);
            System.out.println(evensum);
            System.out.println(oddsum);
            int diff= oddsum - evensum;
            if (diff>0) {
                System.out.println("positive");

            }else if (diff<0) {
                System.out.println("negative");

            }else{
                System.out.println("zero");
            }

            }
        }
