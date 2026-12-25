// Q147: Niven number
// Topic: While Loop

public class Q147 {

    public static void main(String[] args) {
        int num= 153;
        int sum=0;

int temp=num;
while (temp!=0) {
    int modulo= temp%10;
    sum+=modulo;
    temp/=10;

}
 if (num%sum==0) {
        System.out.println("niven number");

    }else{
        System.out.println("not a niven number");
    }

    }
}
