// Q62: Find the gratest of three
// Topic: If Else

public class Q062 {
    public static void main(String[] args) {
        int a= 70;
        int b= 70;
        int c= 80;

        if (a>b && a>c) {
            System.out.println("a is greatest no");

        }
        else if (a==b && a>c) {
            System.out.println("a and b both are equal and greater than c");

        }else if (a==c&&a>b) {
            System.out.println("a and c both are equal and greater than b");

        }else if (b==c && b>a) {
            System.out.println("b and c both are equal and greater than a");

        }

        else if (b>a&&b>c) {
            System.out.println("b is gratest no");

        }else if (c>a&&c>b) {

         System.out.println("c is gratest no");}

         else {
            System.out.println("all are equal");
         }

    }
}
