// Q48: Input tempreature in celcius and convert it to fahrenheit 
// Topic: Introduction, Data Types and Operations

import java.util.Scanner;

public class Q048 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter temp in degree");

        int degree= sc.nextInt();

         degree= ((degree*9/5)+32);
         System.out.println(degree+"fahrenheit");
    }
}
