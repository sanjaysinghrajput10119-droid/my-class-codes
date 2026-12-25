// Q223: Leap year or not using nested if else
// Topic: If Else

public class Q223 {

    public static void main(String[] args) {
        int year = 200;
        if (year % 4 == 0) {
            if (year % 100 != 0) {
                System.out.println("Leap year");

            } else {
                if (year % 400 == 0) {
                    System.out.println("leap year");

                } else {
                    System.out.println("Not a leap year");
                }

            }

        } else {
                System.out.println("Not a leap year");
        }

    }
}
