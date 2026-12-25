// Q228: Switch - month name se days
// Topic: If Else

public class Q228 {

    public static void main(String[] args) {
        String month = "february";
        switch (month) {
            case "january":
            case "march":
            case "may":
            case "july":
            case "august":
            case "october":
            case "december":
                System.out.println("31 Days");
                break;
            case "february":
                System.out.println("28 Days");
                break;
            case "april":
            case "june":
            case "september":
            case "november":
                System.out.println("30 Days");

                break;

            default:
                System.out.println("Enter a valid Month");
                break;
        }

    }
}
