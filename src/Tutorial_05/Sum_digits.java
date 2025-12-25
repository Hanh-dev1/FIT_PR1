package Tutorial_05;

public class Sum_digits {
    public static void main (String [] args) {
        System.out.println(sumDigits(-9));
        System.out.println(sumDigits(10001));
        System.out.println(sumDigits(234));
        System.out.println(sumDigits(10000));

    }

    public static String sumDigits(int num) {
        if (num < 0) {
            return "Invalid Argument: num should not be negative";
        } else if (num > 10000) {
            return "Input Mismatch: num should be an integer between 0 and 10000";
        } else if ( num == 10000) {
            return "10";
        } else {
            int sum = 0;
            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }
            return "" + sum;
        }
    }
}
