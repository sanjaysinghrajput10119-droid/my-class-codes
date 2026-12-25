// Q201: 3rd last number is odd or even
// Topic: If Else

public class Q201 {

    public static void main(String[] args) {
        int number = 234565;
        int y = number / 100;
        if (y % 2 == 0) {
            System.out.println("Even");

        } else {
            System.out.println("Odd");
        }
    }
}
