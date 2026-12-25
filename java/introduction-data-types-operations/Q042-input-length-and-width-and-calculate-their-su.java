// Q42: Input length and width and calculate their sum
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q042 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the length");

        int length = sc.nextInt();
        System.out.println("enter the width");
        int width= sc.nextInt();

        int area= length*width ;
        System.out.println(area);
    }
}
