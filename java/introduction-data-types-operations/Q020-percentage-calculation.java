// Q20: Percentage calculation
// Topic: Introduction, Data Types and Operations

public class Q020 {

    public static void main(String[] args) {
        float maths = 80;
        float english = 40;
        float chemistry= 87;
        float physics= 67;
        float drawing= 45;

        float total = (maths+ english+ chemistry +physics +drawing);

        System.out.println(total);

        float percentage= (total/500)*100;
        System.out.println(percentage);

    }
}
