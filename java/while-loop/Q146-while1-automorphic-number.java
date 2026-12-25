// Q146: While1 automorphic number
// Topic: While Loop

public class Q146 {

    public static void main(String[] args) {
        int num = 25;
        int count = 0;
        int square=num*num;

        int temp=num;
        while (temp!=0) {
            count ++;
            temp/=10;

        }
        int modulo= (int) Math.pow(10,count);
        if (square %modulo==num) {
            System.out.println("automorphic number");

        }else{
            System.out.println("not automorphic number");
        }

        }
    }
