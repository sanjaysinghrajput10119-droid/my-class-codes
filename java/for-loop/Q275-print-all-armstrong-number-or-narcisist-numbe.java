// Q275: Print all Armstrong Number or Narcisist Number from 1 to 1000
// Topic: For Loop

public class Q275 {

    public static void main(String[] args) {
        for (int num = 1; num <= 1000; num++) {
            int temp = num;
            int count = 0;
            int sum = 0;
            while (temp != 0) {
                count++;
                temp /= 10;
            }
            // System.out.println(temp);
            temp = num;
            // System.out.println(temp);
            while (temp != 0) {
                int lastDigit = temp % 10;
                sum += Math.pow(lastDigit, count);
                temp /= 10;
            }
            if (sum == num) {
                System.out.print(num + " ");
            }

        }

    }
}
