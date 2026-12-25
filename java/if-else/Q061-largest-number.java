// Q61: Largest number
// Topic: If Else

public class Q061 {

    public static void main(String[] args) {
        int x= 12;
        int y=34;
        int z=33;

        if (x>y) {
            if (x>z) {
                System.out.println("x is largest");

            }else{
                System.out.println("z is largest");

            }

        }else{
            if (y>z) {
                System.out.println("y is largest");

            }else{
                System.out.println("z is largest");

            }

        }
    }
}
