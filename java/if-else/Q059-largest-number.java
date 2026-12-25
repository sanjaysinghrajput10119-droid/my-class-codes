// Q59: Largest number
// Topic: If Else

public class Q059 {

    public static void main(String[] args) {
        int x= 23;
        int y = 39;
        int z = 34;

        int largest = Integer.MIN_VALUE;
if (x>largest) {
    largest=x;

}if (y>largest){
    largest=y;
}else if (z>largest) {
    largest= z;

}System.out.println("the largest no is  "+ largest);
    }
}
