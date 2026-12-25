// Q148: DECIMAL TO OCTAL
// Topic: While Loop

public class Q148 {

    public static void main(String[] args) {
        int n = 45;
int temp=n;
String octalnumber="";
while (temp!=0) {

    int remainder=temp%8;
    octalnumber=remainder +octalnumber;
    temp/=8;

}
System.out.println(octalnumber);

    }
}
