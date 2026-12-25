// Q10: Operators practice
// Topic: Introduction, Data Types and Operations

public class Q010{

    public static void main(String[] args) {
        Arithimitic Operator
        System.out.println("Arithimitic Operator: ");
        int x = 10;
        int y = 3;
        int z = 10;

        System.out.println("Addition is : " + (x + y));
        System.out.println("Substraction is : " + (x - y));
        System.out.println("Multiplication is : " + (x * y));
        System.out.println("Division is : " + (x / y));
        System.out.println("Modulo is : " + (x % y));

        Relational Operator
        System.out.println("Relational Operator: ");
        System.out.println("X and Y equal or Not (x==y) ? " + (x == y));
        System.out.println("X and Y equal or Not (x!=y) ? " + (x != y));
        System.out.println("X and Y equal or Not (x>y) ? " + (x > y));
        System.out.println("X and Y equal or Not (x<y) ? " + (x < y));
        System.out.println("X and Y equal or Not (x>=y) ? " + (x >= y));
        System.out.println("X and Y equal or Not (x<=y) ? " + (x <= y));
        System.out.println("X and Z equal or Not (x==z) ? " + (x == z));
        System.out.println("X and Z equal or Not (x>=z) ? " + (x >= z));
        System.out.println("X and Z equal or Not (x<=z)? " + (x <= z));

        Logical Operator
        System.out.println("Logical Operator: ");
        boolean p = true;
        boolean q = false;
        boolean r = true;

        System.out.println("Logical && between p and q (p&&q): " + (p && q));
        System.out.println("Logical && between p and r (p&&q): " + (p && r));
        System.out.println("Logical || between p and q (p||q): " + (p || q));
        System.out.println("Logical || between p and r (p||q): " + (p && r));
        System.out.println("Logical &  (!p): " + (!p));
        System.out.println("Logical &  (!!!!!!!!!!!!p): " + (!!!!!!!!!!!!p));
        System.out.println("Logical &  (!!!!!!!!!!!q): " + (!!!!!!!!!!!q));
        System.out.println("Logical operator between p and q !(!!!!!!!p && !q): " + !(!!!!!!!p && !q));
        System.out
                .println("Logical operator between p and q !(!!!!!!!p && !!!!!!!!!!q): " + !(!!!!!!!p && !!!!!!!!!!q));
        System.out.println(
                "Logical operator between p and q !!!(!!!!!!!p || !!!!!!!!!!q): " + !!!(!!!!!!!p || !!!!!!!!!!q));
        System.out.println("Logical operator between p and q !!!(!!!!!!!p || !!!!!!!!!!q && !q) : "
                + !!!(!!!!!!!p || !!!!!!!!!q && !q));

        Bitwise Operator
        System.out.println("Bitwise Operator: ");

        int x1 = 5;
        int x2 = 3;
        int x3 = -90;
        System.out.println("Bitwise &  (x1&x2): " + (x1 & x2));
        System.out.println("Bitwise |  (x1|x2): " + (x1 | x2));
        System.out.println("Bitwise ^  (x1^x2): " + (x1 ^ x2));
        System.out.println("Bitwise ~  (~x1): " + (~x1));
        System.out.println("Bitwise ~  (~x2): " + (~x2));
        System.out.println("Bitwise ~  (~x3): " + (~x3));

        System.out.println(!((x1 & x2) == (x1 % x2)));

        Assignment Operator
        System.out.println("Assignment Operator: ");
        int x4 = 20;
        int x5 = 30;
        System.out.println("x5 is assigned to x4: (x4=x5): " + (x4 = x5));
        System.out.println("Assignment operator (x4+=x5): " + (x4 += x5));
        System.out.println("Assignment operator (x4=+x5): " + (x4 = x5));
        System.out.println("Assignment operator (x4-=x5): " + (x4 -= 5));
        System.out.println("Assignment operator (x4*=x5): " + (x4 *= 4));
        System.out.println("Assignment operator (x4/=x5): " + (x4 /= x5));
        System.out.println("Assignment operator (x4+=x5): " + (x4 %= 100));

        Unary Operator
        System.out.println("Unary Operator: ");
        int x6 = 7;
        System.out.println(x6);// 7
        System.out.println(x6++);// 7
        System.out.println(x6);// 8
        System.out.println(++x6);// 9
        System.out.println(x6);// 9
        System.out.println(x6--);// 9
        System.out.println(x6);// 8
        System.out.println(--x6);// 7
        System.out.println(x6);// 7

    }
}
