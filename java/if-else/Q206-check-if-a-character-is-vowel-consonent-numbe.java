// Q206: Check if a character is vowel , Consonent ,Number or Symbol
// Topic: If Else

public class Q206 {

    public static void main(String[] args) {
        char ch = 'a';
        if (ch >= 'A' && ch <= 'Z') {
            if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                System.out.println(" Bada Vowel");

            } else {
                System.out.println("Bada Consonant");
            }

        } else if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println("Chota Vowel");

            } else {
                System.out.println(" Chota Consonant");
            }

        } else if (ch >= '0' && ch <= '9') {
            System.out.println("It is a Number");

        } else {
            System.out.println("It is a symbol");

        }

    }
}
