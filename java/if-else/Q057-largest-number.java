// Q57: Largest number
// Topic: If Else

public class Q057 {

    public static void main(String[] args) {
        int x=39;
        int y = 45;
        int result = Integer.MIN_VALUE;
        if (x>y){
            result = x;
        }else if (x==y){
            result = y;}

        else {
            result =y;

        } if (x!= y){
            System.out.println("the largest value is   " + result);
        }else{
            System.out.println("both are equal");
        }
    }
}
