// Q95: Input marks and print grades . a for 90+, b for 80+, c for 60-74, D for 33-59, other wise fail
// Topic: If Else

public class Q095 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter marks");

        int marks = sc.nextInt();
        if (marks>=90) {
            System.out.println("A");

        }else if (marks>=89 || marks>=75) {
            System.out.println("B");

        }else   if (marks>=74 || marks>=60) {
            System.out.println("C");

        }else   if (marks>=59 || marks>=33) {
            System.out.println("D");

        }else{
            System.out.println("fail");
        }

    }
}
