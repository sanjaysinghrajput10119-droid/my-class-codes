// Q180: Char input - IndexOutOfBoundsException example
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q180 {

    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a Character ");
        char ch=obj.next().charAt(5);
        System.out.println(ch);

        obj.close();

    }
}
