// Q205: Check if a character is uppercase ,lowercase number and symbol
// Topic: If Else

import java.util.Scanner;

public class Q205 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char ch = sc.next().charAt(0);
        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Uppercase");

        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println("Lowercase");

        } else if (ch >= '0' && ch <= '9') {
            System.out.println("Number");

        } else {
            System.out.println("Symbol");

        }
    }
}
