// Q116: Number : 78654876
// Topic: For Loop

public class Q116 {

    public static void main(String[] args) {
        int oddcount=0;
        int evencount=0;
        int num = 78654876;

        for (int i = num; i !=0; i/=10) {
            if (i%2==0) {
                evencount++;
               System.out.println(evencount);

            }else{
                oddcount++;
               System.out.println(oddcount);
            }

        }
        System.out.println( "even count is :"+evencount);
        System.out.println("odd count is :"+oddcount);
    }
}
