// Q122: Reverse of a number
// Topic: For Loop

public class Q122 {

    public static void main(String[] args) {
        int num = 32168;
        int reverse = 0;
        for (int i = num; i != 0; i /= 10) {
            int x = i % 10;
            reverse = reverse * 10 + x;//  + is concatanation

        }
        System.out.print(reverse);
    }
}
