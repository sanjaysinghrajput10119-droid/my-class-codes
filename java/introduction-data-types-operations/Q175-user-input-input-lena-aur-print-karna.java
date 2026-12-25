// Q175: User Input - Input lena aur print karna
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q175 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the value 1: ");
        byte x = sc.nextByte();

        System.out.println("Enter the value 2: ");
        byte y = sc.nextByte();
        System.out.println(x + y);
    }
}
