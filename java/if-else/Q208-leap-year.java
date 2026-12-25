// Q208: Leap Year
// Topic: If Else

public class Q208 {

    public static void main(String[] args) {
        int year = 100;
        if (((year % 4 == 0) && (year % 100 != 0)) || (year % 400 == 0)) {
            System.out.println("Leap Year");

        } else {
            System.out.println("Not a Leap Year");
        }
    }
}
