// Q41: Input two no and print their division
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q041 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the no");

        int no1 = sc.nextInt();
        int no2= sc.nextInt();

        int divide= no1/no2;
        System.out.println(divide);
    }
}
