// Q93: Input two no and print gratest number
// Topic: If Else

import java.util.Scanner;

public class Q093 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the no");
        int a= sc.nextInt();
        int b= sc.nextInt();
        if (a>b) {
            System.out.println("a is gratest");

        }else if (a==b) {
            System.out.println("both are equal");

        }

        else{
            System.out.println("b is gratest");
        }

    }
}
