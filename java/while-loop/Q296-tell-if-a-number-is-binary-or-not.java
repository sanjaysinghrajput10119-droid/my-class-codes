// Q296: Tell if a Number is Binary or Not
// Topic: While Loop

public class Q296 {

    public static void main(String[] args) {
        int binary = 101311101;
        boolean isBinary = true;
        int temp = binary;
        while (temp != 0) {
            int lastDigit = temp % 10;
            if (lastDigit != 0 && lastDigit != 1) {
                isBinary=false;
                break;
            }
            temp/=10;
        }
        if (isBinary) {
            System.out.println("Number "+ binary + " is a Binary Number");
        }else{
            System.out.println("Number "+ binary + " is not a Binary Number");
        }
    }
}
