// Q81: Largest number
// Topic: If Else

public class Q081 {

    public static void main(String[] args) {
        int x= 23;
        int y = 45;
        int z= 67;

        int largest = (x>y) ? ((x>z)?(x):(y)) : ((y>z)?(y):(z));
        System.out.println(largest);

    }
}
