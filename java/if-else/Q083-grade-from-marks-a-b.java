// Q83: Grade from marks (A+, B+...)
// Topic: If Else

public class Q083 {

    public static void main(String[] args) {
        int a =10;
        int b = 10;
        int c  =10 ;
        if (a+b >c && b+c>a && c+a>b)  {
            if (a==b && b==c) {
                System.out.println("its a equilateral triangle");

            }else if (a==b || b==c||c==a) {
                System.out.println("isoceles triangle");

            }else   {
                System.out.println("scalen triangle");
            }

        }else{
            System.out.println("not a  triangle");
        }

    }

}
