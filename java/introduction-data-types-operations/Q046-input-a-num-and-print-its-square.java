// Q46: Input a num and print its square 
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q046 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the no");

        int no1 = sc.nextInt();
        int square = no1*no1;
        System.out.println(square);
    }
}
