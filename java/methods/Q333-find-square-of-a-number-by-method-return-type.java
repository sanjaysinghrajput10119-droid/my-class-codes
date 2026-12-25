// Q333: Find Square of a Number by method : return type void , two parameters
// Topic: Methods

public class Q333 {

    public static void squareNumber(int number, int square) {
        // int number = 8;
        // int square = number * number;
        square = number * number;
        System.out.println("Square of a Number is : " + square);

    }

    public static void main(String[] args) {
        int number1 = 8;
        int number2 = 0;
        squareNumber(number1, number2);
    }
}
