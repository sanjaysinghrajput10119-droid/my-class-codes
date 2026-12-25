// Q123: Check whether the number is pallindrome or not
// Topic: For Loop

public class Q123 {

    public static void main(String[] args) {
        int num= 121;
        int reverse= 0;

        for (int i = num; i !=0; i/=10) {
            int x= i%10;

            reverse=reverse*10+x;

        }
        System.out.println(reverse);
        if (num==reverse) {
            System.out.println("the number is a pllindrome ");

        }else{
            System.out.println("not a pallindrome");
        }

    }
}
