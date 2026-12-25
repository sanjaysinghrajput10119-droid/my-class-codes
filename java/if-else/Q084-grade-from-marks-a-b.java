// Q84: Grade from marks (A+, B+...)
// Topic: If Else

public class Q084 {

    public static void main(String[] args) {
        int a = 10;
        int b=10;
        int c= 6;

if (a+b>c ) {
    if (b+c>a) {
        if (c+a>b) {
            if (a==b) {
                System.out.println("isoceles triangle");

                if (b==c) {
                    System.out.println("equilateral triangle");

                }else{
                    System.out.println("scalen triangle");

                }

            }else{

            }

        }else{
            System.out.println("not a triangle");

        }

    }else{
        System.out.println("not a triangle");

}

}else {
    System.out.println("not a triangle");
}
    }
}
