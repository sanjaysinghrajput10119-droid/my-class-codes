// Q179: Char input - Input lena aur print karna
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q179 {

    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter a Character ");
        char ch=obj.next().charAt(0);
        System.out.println(ch);

        obj.close();

    }
}
