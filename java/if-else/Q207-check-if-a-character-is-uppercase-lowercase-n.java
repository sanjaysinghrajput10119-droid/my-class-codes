// Q207: Check if a character is uppercase ,lowercase number and symbol
// Topic: If Else

public class Q207 {

    public static void main(String[] args) {
        char ch = 'A';
        if (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z') {
            if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' || ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                System.out.println(" Vowel");

            } else {
                System.out.println(" Consonant");
            }

        } else if (ch >= '0' && ch <= '9') {
            System.out.println("It is a Number");

        } else {
            System.out.println("It is a symbol");

        }

    }
}
