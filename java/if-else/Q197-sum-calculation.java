// Q197: Sum calculation
// Topic: If Else

public class Q197 {

    public static void main(String[] args) {
        int number = 9876545;
        int remaider5 = number % 5;
        int remaider3 = number % 3;
        int sum = remaider3 + remaider5;
        if (sum % 7 == 0) {
            System.out.println("Yes");

        } else {
            System.out.println("No");
        }
    }
}
