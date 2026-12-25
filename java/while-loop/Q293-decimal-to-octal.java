// Q293: Decimal to Octal
// Topic: While Loop

public class Q293 {

    public static void main(String[] args) {

        int number = 45;
        int temp = number;
        String octalNumber = "";
        while (temp != 0) {
            int remainder = temp % 8;
            octalNumber = remainder + octalNumber;
            temp /= 8;

        }
        System.out.println("The Binary Number is : " + octalNumber);
    }
}
