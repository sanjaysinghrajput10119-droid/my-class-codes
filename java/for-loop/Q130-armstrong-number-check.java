// Q130: Armstrong number check
// Topic: For Loop

public class Q130 {

    public static void main(String[] args) {
        int number = 1634;
        int count = 0;
        for (int i = number; i !=0; i/=10) {
            count++;

        }
        int sum=0;
        for (int i = number; i !=0; i/=10) {
            int lastdigit=i%10;
            sum+= Math.powExact(lastdigit, count);

        }
        if (sum== number) {
            System.out.println("is armstrong");

        }else{
            System.out.println("not a armstromg");
        }
    }
}
