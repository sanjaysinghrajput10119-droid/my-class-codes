// Q144: 1 to 100 me 3 ya 5 ke multiple skip (while loop)
// Topic: While Loop

public class Q144 {

    public static void main(String[] args) {
        int i = 1;
        while (i<=100) {
            if (i%3==0 || i%5==0) {
                i++;
                continue;
            }
                System.out.print(i+"  ");
                i++;
            }

        }
    }
