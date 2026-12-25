// Q92: Input a no and check whether the no is even or odd
// Topic: If Else

import java.util.Scanner;

public class Q092 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the no");

        int i = sc.nextInt();

        if (i%2==0) {
            System.out.println("even");

        }else{
            System.out.println("odd");
        }
    }
}
