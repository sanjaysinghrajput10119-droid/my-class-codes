// Q47: Input marks in 5 subjects andd calculate total marks
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q047 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter hindi marks:");

        int hindi = sc.nextInt();
        System.out.println("enter hindi marks:");
        int english = sc.nextInt();
        System.out.println("enter english marks:");
        int maths = sc.nextInt();
        System.out.println("enter maths marks:");
        int chemistry= sc.nextInt();
        System.out.println("enter chemistry marks:");
        int physics = sc.nextInt();
        System.out.println("enter physics marks:");

        int total= hindi+english+maths+chemistry+physics;
        System.out.println(total);
    }
}
