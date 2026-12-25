// Q163: Type Casting
// Topic: Introduction, Data Types and Operations

public class Q163 {

    public static void main(String[] args) {

        //Implicit Typecasting
        byte b = 67;
        short s = b;
        int i = s;
        long l = i;
        float f = l;
        double d = f;
        System.out.println("byte : " + b);//67
        System.out.println("short s=b: " + s);//67
        System.out.println("int i=s: " + i);//67
        System.out.println("long l=i: " + l);//67
        System.out.println("float f=l: " + f);//67.0
        System.out.println("double d=f: " + d);//67.0

        //Explicit Typecasting
        double d1=130.3456234567898723456789234567812345665;
        float f1=(float)d1;
        long l1=(long)f1;
        int i1=(int)l1;
        short s1=(short)i1;
        byte b1=(byte)s1;
        System.out.println("double: "+d1);
        System.out.println("float f1=(float)d1: "+f1);
        System.out.println("long l1=(long)f1:  "+l1);
        System.out.println("int i1=(int)l1: "+i1);
        System.out.println("short s1=(short)i1: "+s1);
        System.out.println("byte b1=(byte)s1: "+b1);

    }
}
