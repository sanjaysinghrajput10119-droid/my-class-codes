// Q311: Armstrong number — accha tarika (loosely coupled methods)
// Topic: Methods

public class Q311 {
    public static int countNumber(int number, int count) {
        while (number != 0) {
            count++;
            number /= 10;
        }
        return count;

    }

    public static int sumOfPowerDigits(int number, int sum) {
        int count = countNumber(number, 0);
        while (number != 0) {
            int lastDigit = number % 10;
            int power = (int) Math.pow(lastDigit, count);
            sum += power;
            number /= 10;
        }
        return sum;
    }

    public static boolean isArmstrong(int number) {
        int sum = sumOfPowerDigits(number, 0);
        if (sum == number) {
            return true;

        } else {
            return false;

        }
    }

    public static void main(String[] args) {
        int number = 1634;
        boolean isArmstrong = isArmstrong(number);
        System.out.println("The Number is Armstrong Number ? : " + isArmstrong);

    }
}
