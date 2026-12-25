// Q137: Niven number
// Topic: For Loop

public class Q137 {

    public static void main(String[] args) {
        int sum=0;
        for (int num = 1; num <=1000; num++) {

int temp=num;
int modulo=0;
while (temp!=0) {
     modulo=temp%10;
     sum+=modulo;
     temp/=10;

}
         if (num%sum==0) {
        System.out.println("niven");

     }       else{
        System.out.println("not");
     }
    }
    }
}
