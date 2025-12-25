package Tutorial_04;

public class toBinary {
    public static void main (String [] args) {
        System.out.println(decimalToBinary(-1));
        System.out.println(decimalToBinary(0));
        System.out.println(decimalToBinary(5));
        System.out.println(decimalToBinary(3000000));
    }

    public static String decimalToBinary(int decimal) {
        if(decimal < 0) {
            return "Invalid decimal: Decimal should be an integer that is positive and smaller than or equal to 2147483647.";
        }
        if (decimal == 0) {
            return "0";
        }
        String binary = " ";
        while (decimal > 0) {
            int remainder = decimal % 2;
            binary = remainder + binary;
            decimal = decimal / 2;
        }
        return binary;
    }
}
