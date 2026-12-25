// Q64: Largest number
// Topic: If Else

import java.util.Scanner;

public class Q064 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter three numbers");

        int x = sc.nextInt();
        int y= sc.nextInt();
        int z = sc.nextInt();

        if (x>y && x>z) {
            System.out.println("x is largest");

        }else if (y>x && y>z) {
            System.out.println("y is largest");

        }else if (z>x && z>y) {
            System.out.println("z is largest");

        } else if (x==y && x>z) {
            System.out.println("x and y both are equal and grater than z");

        }else if (y==z && y>x) {
            System.out.println("y and z both are equal and greater than x");

        }else if (z==x && z>y) {
            System.out.println(" x and z both are equal and greater than y");

        }else {
            System.out.println("all are equal");
        }

        }
    }
