// Q220: Triangle check
// Topic: If Else

public class Q220 {

    public static void main(String[] args) {
        int x = 10;
        int y = 10;
        int z = 9;

        if (x + y > z) {
            if (x + z > y) {
                if (y + z > x) {
                    if (x == y) {
                        //x is equal to y
                        if (x == z) {
                            //x is equal to z and y
                            System.out.println("it is an equilateral triangle");

                        } else {
                            //x is equal to y but not equal to z
                            System.out.println("it is a isosceles triangle");
                        }
                    } else {
                        //x is not equal to y
                        if (x == z) {
                            //x is equal to z
                            System.out.println("it is an isosceles triangle");
                        } else {
                            // x not equal to z
                            if (y == z) {
                                // y is equal to z
                                System.out.println("it is an isosceles triangle");
                            } else {
                                //x not equal to z ,y
                                System.out.println("it is a scalene triangle");
                            }
                        }

                    }

                } else {
                    System.out.println("it is not a triangle");

                }
            } else {
                System.out.println("it is not a triangle");

            }

        } else {
            System.out.println("it is not a triangle");

        }
    }
}
