// Q227: Switch - month ke days (grouped cases)
// Topic: If Else

public class Q227 {

    public static void main(String[] args) {
        int month = 6;
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("31 Days");
                break;
            case 2:
                System.out.println("28 Days");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("30 Days");

                break;

            default:
                System.out.println("Enter a valid Month");
                break;
        }

    }
}
