// Q34: Operators practice
// Topic: Introduction, Data Types and Operations

public class Q034 {

    public static void main(String[] args) {
        System.out.println("Assignment Operator: ");
        int x4 = 20;
        int x5 = 30;
        System.out.println("x5 is assigned to x4: (x4=x5): " + (x4 = x5));
        System.out.println("Assignment operator (x4+=x5): " + (x4 += x5)); //means x4 me x5 ko add kiya he
        System.out.println("Assignment operator (x4=+x5): " + (x4 = x5));
        System.out.println("Assignment operator (x4-=x5): " + (x4 -= 5));
        System.out.println("Assignment operator (x4*=x5): " + (x4 *= 4));
        System.out.println("Assignment operator (x4/=x5): " + (x4 /= x5));
        System.out.println("Assignment operator (x4+=x5): " + (x4 %= 100));
    }
}
