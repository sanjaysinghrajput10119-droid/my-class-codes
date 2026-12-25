// Q334: Find Square of a Number by method : return type int , two parameters
// Topic: Methods

public class Q334 {

    public static int squareNumber1(int number, int square) {
        // int number = 8;
        // int square = number * number;
        square = number * number;
        // System.out.println("Square of a Number is : " + square);
        return square;

    }

    public static void main(String[] args) {
        int number1 = 8;
        int number2 = 0;
        int result = squareNumber1(number1, number2);
        System.out.println("Square of a Number is : " + result);
    }
}
