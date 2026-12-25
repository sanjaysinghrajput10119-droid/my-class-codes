// Q2: Variables practice
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q002 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the value");

        byte b= sc.nextByte();
        System.out.println("enter the second value");
        byte c= sc.nextByte();

        byte d=(byte)(b+c);
        System.out.println(d);

    }
}
