// Q9: Type casting
// Topic: Introduction, Data Types and Operations

public class Q009 {
    public static void main(String[] args) {
        implicit type casting
        byte b = 127;
        short s = b;
        int i = s;
        long li = i;
        float f = li;
        double d = f;
        System.out.println("The value of byte is:" + b);
        System.out.println("The value of short is:" + s);
        System.out.println("The value of int:"+i);
        System.out.println("The value of long is:" + li);
        System.out.println("The value of float is:" + f);
        System.out.println("The value of double is:" + d);

        explicit type casting

        double di=134.37493474937439473483437;
        float fi = (float)di;
        long l =(long)fi;
        short si =(short)l;
        int k  =(int)si;
        byte bi = (byte)k;
        long l1 =(byte)bi;

        System.out.println("the value of double:"+ di);
        System.out.println("the value of float:"+ fi);
        System.out.println("the value of long:"+ l);
        System.out.println("the value of short:"+ si);
        System.out.println("the value of int:"+ bi);
        System.out.println("the value of byte:"+ l1);
        System.out.println("the value of long:"+ di);

    }

}
