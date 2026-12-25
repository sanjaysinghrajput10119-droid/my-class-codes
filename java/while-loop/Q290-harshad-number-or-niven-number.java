// Q290: Harshad Number or niven Number
// Topic: While Loop

import java.util.Scanner;

public class Q290 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int number=sc.nextInt();

        int temp=number;
        int digitSum=0;
        while (temp!=0) {
            int digit=temp%10;
            digitSum+=digit;
            temp/=10;

        }
        if (number%digitSum==0) {
            System.out.println("Yes you are a harshad Number ");

        }else{
            System.out.println("  you are  not a harshad Number ");

        }
    }
}
