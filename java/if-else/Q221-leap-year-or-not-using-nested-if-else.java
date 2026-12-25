// Q221: Leap year or not using nested if else
// Topic: If Else

public class Q221 {

    public static void main(String[] args) {
        int year=2056;
        if (year%400==0) {
            System.out.println("Leap Year");

        }else{
            if (year%4==0) {
                if (year%100!=0) {
                    System.out.println("Leap year");

                }else{
                    System.out.println("Not a leap year");
                }

            }else{
                System.out.println("Not a leap year");
            }
        }

    }
}
