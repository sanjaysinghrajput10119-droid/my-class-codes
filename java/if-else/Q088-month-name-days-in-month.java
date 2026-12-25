// Q88: Month name / days in month
// Topic: If Else

public class Q088 {

    public static void main(String[] args) {
        int month = 2;
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("31days");

                break;
            case 2:
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("30 days");
                break;
             case 13:
                System.out.println("invalid month");
                break;
            default:
                break;
        }
    }
}
