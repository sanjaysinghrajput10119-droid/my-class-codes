// Q63: Find if a person is eligible for vote or not
// Topic: If Else

import java.util.Scanner;

public class Q063 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in) ;

System.out.println("enter the no");

        int num= sc.nextInt();

        if (num<0&& num%2==0) {
          System.out.println("negative even");}

          else if (num<0 && num%2==-1) {
            System.out.println("negative odd");

        }

        else if (num>0&& num%2==0) {
            System.out.println("positive even");}

            else{
                System.out.println("positive odd");
            }sc.close();
        }

    }
