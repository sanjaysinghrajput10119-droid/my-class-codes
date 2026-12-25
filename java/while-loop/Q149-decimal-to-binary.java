// Q149: DECIMAL TO BINARY
// Topic: While Loop

public class Q149 {

    public static void main(String[] args) {
        int n = 45;
int temp=n;
String binarynumber="";
while (temp!=0) {

    int remainder=temp%2;
    binarynumber=remainder +binarynumber;
    temp/=2;

}
System.out.println(binarynumber);

    }
}
