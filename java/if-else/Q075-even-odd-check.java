// Q75: Even / odd check
// Topic: If Else

public class Q075 {

    public static void main(String[] args) {
        int num = 234581;
        int x = num % 10;// 7
        if (x % 2 == 0) {
            System.out.println("even");

        } else {
            System.out.println("odd");
        }

        num = num / 10;// 23456

        int y = num % 10;// 6
        if (y % 2 == 0) {
            System.out.println("even");

        } else {
            System.out.println("odd");
        }
        num = num / 10;// 2345

        int z = num % 10;// 5
        if (z % 2 == 0) {
            System.out.println("even");

        } else {
            System.out.println("odd");
        }

        num = num / 10;// 234
        int k = num % 10;// 4
        if (k % 2 == 0) {
            System.out.println("even");

        } else {
            System.out.println("odd");
        }
        num = num / 10;// 23
        int l = num % 10;// 3
        if (l % 2 == 0) {
            System.out.println("even");

        } else {
            System.out.println("odd");
        }
        num = num / 10;// 2

        int m = num % 10;// 0
        if (m % 2 == 0) {
            System.out.println("even");

        } else {
            System.out.println("odd");
        }

        int odd = x + z + l;
        int even = y + k + m;

        System.out.println(odd);
        System.out.println(even);

        int diff = odd - even;
        System.out.println(diff);
        if (diff > 0) {
            System.out.println("positive");

        } else if (diff == 0) {
            System.out.println("zero");

        } else {
            System.out.println("negative");
        }
    }
}
