// Q56: Input lena aur print karna
// Topic: If Else

import java.util.Scanner;

public class Q056 {

    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        int x= sc.nextInt();
        int y= sc.nextInt();

        if (x>y) {
            System.out.println("x is greater than y");

        }else if (x==y) {
            System.out.println("both are equal");

        }else {
            System.out.println("y is greater than x");
        }
    }
}
