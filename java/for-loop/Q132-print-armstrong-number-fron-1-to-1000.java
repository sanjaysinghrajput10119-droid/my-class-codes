// Q132: Print armstrong number fron 1 to 1000
// Topic: For Loop

public class Q132 {

    public static void main(String[] args) {
        for (int num = 1; num <=1000; num++) {
            int count =0;
        int sum= 0;
        int temp= num;
        while ( temp!=0) {

            count++;
            temp/=10;

        }
temp=num;

        while (temp!=0) {
int lastdigit = temp%10;

sum+=Math.powExact(lastdigit, count);

temp/=10;

        }
      if (sum==num) {
            System.out.println(num);

        }
    }

}

        }
