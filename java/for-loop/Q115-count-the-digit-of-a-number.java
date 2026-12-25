// Q115: Count the digit of a number
// Topic: For Loop

public class Q115 {

    public static void main(String[] args) {
        int n = 23456833;
        int count=0;

        for (int i = n; i !=0; i/=10) {

             count ++;
             System.out.println("i value is :"+i);
             System.out.println("count is :" + count);

        }
        System.out.println(count);
    }
}
