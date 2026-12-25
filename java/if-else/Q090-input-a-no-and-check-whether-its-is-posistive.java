// Q90: Input a no and check whether its is posistive
// Topic: If Else

import java.util.Scanner;

public class Q090 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the no");
        int no = sc.nextInt();

        if (no<0) {
            System.out.println("negative");
        }else{
            System.out.println("positive");
        }
    }
}
