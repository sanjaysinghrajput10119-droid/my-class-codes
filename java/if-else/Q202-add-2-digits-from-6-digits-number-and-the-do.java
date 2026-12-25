// Q202: Add 2 digits from 6 digits number and the do modulo with 5 and if number is odd or even
// Topic: If Else

public class Q202 {
    public static void main(String[] args) {
        int number = 234567;
        int x = number % 100;// 67
        number = number / 100;// 2345
        int y = number % 100;// 45
        number = number / 100;// 23
        int z = number % 100;// 23
        number = number / 100;// 0

        int sum = x + y + z;
        System.out.println("Sum is : " + sum);
        int mod = sum % 5;
        System.out.println("Mod is : " + mod);
        if (mod % 2 == 0) {
            System.out.println("Even");

        } else {
            System.out.println("Odd");
        }

    }

}
