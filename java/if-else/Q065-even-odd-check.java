// Q65: Even / odd check
// Topic: If Else

public class Q065 {

    public static void main(String[] args) {
        int x = -10;

        if (  x>0 &&   x%2==0 && x!=0) {
            System.out.println("number is even");

        }else if (x>0 &&x%2==1) {
            System.out.println("number is odd");

        }else if (x<0 && x%2==0) {
            System.out.println("negative even");

        }else if (x<0 && x%2==1) {
            System.out.println("negative odd");

        }else {
            System.out.println("zero");
        }

    }
}
