// Q198: Style Marna
// Topic: If Else

public class Q198 {

    public static void main(String[] args) {
        int number = 9876545;
        if (((number % 5) + (number % 3)) % 7 == 0) {
            System.out.println("Yes");

        } else {
            System.out.println("No");
        }
    }
}
