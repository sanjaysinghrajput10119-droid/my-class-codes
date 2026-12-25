// Q33: Type casting (byte to short to int)
// Topic: Introduction, Data Types and Operations

public class Q033{
    public static void main (String [] args){
     byte b= 120;
     short s= b;
     int i= s;
     long l= i ;
     float f = i;
     double d= f;

     System.out.println(b);
     System.out.println(s);
     System.out.println(i);
     System.out.println(l);
     System.out.println(f);
     System.out.println(d);

     double d1 = 139;
     float fo =(float) d1;
     long lo= (long) fo;
     int in = (int)lo;
    short sh = (short)in;
     byte by= (byte)sh;

     System.out.println(d1);
     System.out.println(fo);
     System.out.println(lo);
     System.out.println(in);
     System.out.println(sh);
     System.out.println(by);

    }
}
