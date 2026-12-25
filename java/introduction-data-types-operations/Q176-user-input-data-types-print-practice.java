// Q176: User Input - Data types print practice
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q176 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of byte: ");
        byte x = sc.nextByte();
        System.out.println(x);

        System.out.println("Enter the value of short: ");
        short s = sc.nextShort();
        System.out.println(s);

        System.out.println("Enter the value of int: ");
        int i = sc.nextInt();
        System.out.println(i);

        System.out.println("Enter the value if long: ");
        long l = sc.nextLong();
        System.out.println(l);

        System.out.println("Enter the value of float: ");
        float f = sc.nextFloat();
        System.out.println(f);

        System.out.println("Enter the value of double: ");
        double d = sc.nextDouble();
        System.out.println(d);

    }
}
