// Q94: Input marks and print pass if marks are 33 or avobe ; other wise print fail
// Topic: If Else

import java.util.Scanner;

public class Q094 {

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter marks");
        int marks = sc.nextInt();

        if (marks>=33) {
            System.out.println("pass");

        }else {
            System.out.println("fail");
        }

     }
}
