// Q215: Ternary operator Largest Between two Numbers
// Topic: If Else

public class Q215 {

    public static void main(String[] args) {
        int x = 56;
        int y = 65;
        // if (x > y) {
        // System.out.println("X is largest Number");

        // } else if (x == y) {
        // System.out.println("The Values are equal");

        // }else{
        // System.out.println("Y is Largest");
        // }
        String z = (x > y) ? ("X is largest") : ("Y is largest");
        System.out.println(z);

    }
}
