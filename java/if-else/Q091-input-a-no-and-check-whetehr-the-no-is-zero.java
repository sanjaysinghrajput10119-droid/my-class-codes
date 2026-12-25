// Q91: Input a no and check whetehr the no is zero
// Topic: If Else

import java.util.Scanner;

public class Q091 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the no");
        int i = sc.nextInt();

        if (i<0 && i!=0) {
            System.out.println("negative");

        }else if (i>0 && i!=0) {
            System.out.println("positive");

        }else{
            System.out.println("zero");
        }

    }
}
