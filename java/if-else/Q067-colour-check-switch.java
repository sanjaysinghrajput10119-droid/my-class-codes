// Q67: Colour check (switch)
// Topic: If Else

import java.util.Scanner;

public class Q067 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the colour");
        String colour = sc.nextLine();

        if (colour .equals("green")) {
            System.out.println("you can go");

        }else if (colour .equals("yellow")) {
            System.out.println(" slow down");

        }else if (colour .equals("red") ) {
            System.out.println("stop");

        }else   {
            System.out.println("invalid colour");
        }

    }
}
