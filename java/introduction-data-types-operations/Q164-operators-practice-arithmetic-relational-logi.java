// Q164: Operators practice (arithmetic, relational, logical)
// Topic: Introduction, Data Types and Operations

public class Q164 {

    public static void main(String[] args) {
        // Arithimitic Operator
        System.out.println("Arithimitic Operator: ");
        int x = 10;
        int y = 3;
        int z = 10;

        System.out.println("Addition is : " + (x + y));
        System.out.println("Substraction is : " + (x - y));
        System.out.println("Multiplication is : " + (x * y));
        System.out.println("Division is : " + (x / y));
        System.out.println("Modulo is : " + (x % y));

        // Relational Operator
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

        // Logical Operator
        System.out.println("Logical Operator: ");
        boolean a = true;
        boolean b = false;
        boolean c = true;
        System.out.println("Logical and between a and b: (a&&b): " + (a && b));// false
        System.out.println("Logical or between a and b: (a||b): " + (a || b));// true
        System.out.println("Logical not : (!a): " + (!a));// false
        System.out.println("Logical not : (!a): " + (!!!!!!!!!!a));// true
        System.out.println("Logical not : (!a): " + (!!!!!b));// true
        System.out.println("Logical and between a and c: (a&&c): " + (a && c));// true
        System.out.println("Logical and between a and c: (a||c): " + (a || c));// true
        System.out.println("Logical operator between a and b: !(!a && b): " + !(!a && b));// true
        System.out.println("Logical operator between a and b: !(!a && !!c): " + !(!a && !!c));// true
        System.out.println("Logical operator between a and b: !(!a || !!c): " + !(!a || !!c));// false
        System.out.println("Logical operator between a and b: !!!(!a || !c): " + !!!(!a || !c));// true

        // Bitwise Opeartor
        System.out.println("Bitwise Opeartor: ");
        int p = 5;
        int q = 3;
        int r = 90;
        System.out.println("Bitwise & between p and q : (p&q): " + (p & q));
        System.out.println("Bitwise | between p and q : (p|q): " + (p | q));
        System.out.println("Bitwise ^ between p and q : (p^q): " + (p ^ q));
        System.out.println("Bitwise ~ in p  : (~p): " + (~p));
        System.out.println("Bitwise ~ in q : (~q): " + (~q));
        System.out.println("Bitwise ~ in r : (~r): " + (~r));

        System.out.println(!((p & q) == (p / 4)));

        // Assignment Operator
        System.out.println("Assignment Operator: ");
        int x1 = 10;
        int x2 = 20;
        System.out.println("x2 is assigned to x1 (x1=x2) : " + (x1 = x2));
        System.out.println("Assigned value is (x1+=6) : " + (x1 += 6));
        System.out.println("Assigned value is (x1=+30) : " + (x1 = +30));
        System.out.println("Assigned value is (x1=x2=x1=x2=) : " + (x1=x2=x1=x2=x1));
        System.out.println("Assigned value is (x1 -= 6) : " + (x1 -= 6));
        System.out.println("Assigned value is (x1 *= 5) : " + (x1 *= 5));
        System.out.println("Assigned value is (x1 /= 6) : " + (x1 /= 6));
        System.out.println("Assigned value is (x1 %= 6) : " + (x1 %= 6));

        // Unary Operator
        System.out.println("Unary Operator: ");
        int x3=7;
        System.out.println(x3);//7
        System.out.println(x3++);//7
        System.out.println(x3);//8
        System.out.println(++x3);//9
        System.out.println(x3);//9
        System.out.println(x3--);//9
        System.out.println(x3);//8
        System.out.println(--x3);//7
        System.out.println(x3);//7

    }
}
