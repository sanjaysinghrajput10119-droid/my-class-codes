// Q72: Input lena aur print karna
// Topic: If Else

import java.util.Scanner;

public class Q072 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value");
        int x = sc.nextInt();
        if (x % 3 == 0 & x % 5 == 0) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
        sc.close();
    }
}
