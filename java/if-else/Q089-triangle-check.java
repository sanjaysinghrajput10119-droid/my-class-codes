// Q89: Triangle check
// Topic: If Else

import java.util.Scanner;

public class Q089 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.println("Enter three sides:");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        if (a + b > c) {
            if (a + c > b) {
                if (b + c > a) {

                    if (a == b) {
                        if (b == c) {
                            System.out.println("Equilateral Triangle");
                        } else {
                            System.out.println("Isosceles Triangle");
                        }
                    } else {
                        if (b == c) {
                            System.out.println("Isosceles Triangle");
                        } else {
                            if (a == c) {
                                System.out.println("Isosceles Triangle");
                            } else {
                                System.out.println("Scalene Triangle");
                            }
                        }
                    }

                } else {
                    System.out.println("Not a Triangle");
                }
            } else {
                System.out.println("Not a Triangle");
            }
        } else {
            System.out.println("Not a Triangle");
        }

        sc.close();
    }
}
