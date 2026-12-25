// Q106: 2) when divided by 9 , the remainder should be 7
// Topic: For Loop

public class Q106 {

    public static void main(String[] args) {
        int count =0;
        for (int i = 200; i <=700; i++) {

            if (i%5==4 && i%9==7) {

                System.out.println(i+"  ");
                count++;
            }

        }
        System.out.println(count);
    }
}
