// Q71: Divisibility check
// Topic: If Else

import java.util.Scanner;

public class Q071 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the value");
        int x = sc.nextInt();

        if (x % 3 == 0) {
            System.out.println("yes it is divisble");

        } else {
            System.out.println("no it is not divisible");
        }

    }
}
