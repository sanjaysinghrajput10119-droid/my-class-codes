// Q219: Triangle or not
// Topic: If Else

public class Q219 {

    public static void main(String[] args) {
        int a = 4;
        int b = 4;
        int c = 14;

        if (a + b > c && b + c > a && a + c > b) {
            // this is a valid triangle
            if (a == b && b == c) {
                System.out.println("Equilateral Triangle");

            } else if (a == b || b == c || a == c) {
                System.out.println("Isoceles Triangle");

            } else {
                System.out.println("Scalen Triangle");

            }

        } else {
            // this is not a valid triangle
            System.out.println("This is not a valid Triangle");

        }
    }
}
