// Q40: Input two no and print their product
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q040 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the no");

        int no1 = sc.nextInt();
        int no2= sc.nextInt();

        int multi= no1*no2;
        System.out.println(multi);
    }
}
