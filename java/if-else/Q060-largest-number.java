// Q60: Largest number
// Topic: If Else

public class Q060 {

    public static void main(String[] args) {
        int x = 29;
        int y= 67;
        int z= 34;
        if (x>y) {
            if (x>z) {
                System.out.println("x is largest");  //x>y>z
            }
            else {
                System.out.println(" z largest ");  //z>x
            }

        }else{ //y>x
            if (y>z){
                System.out.println("y is largest");

            }else {
                System.out.println("z is largest");
            }

        }
    }
}
