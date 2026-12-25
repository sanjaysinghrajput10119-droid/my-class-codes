// Q129: Sum calculation
// Topic: For Loop

public class Q129 {

    public static void main(String[] args) {

        int count=0;
        for (int i = 1; i <=1000; i/=10) {
            int modulo= i%10;
            count++;
int sum=0;

            for (int j = i; j <= Math.pow(modulo,count); j++) {
sum+=i;

            }
if (sum==i) {
    System.out.println("the number is");

}

            }

        }
    }
