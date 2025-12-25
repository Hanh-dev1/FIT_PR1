package Tutorial_07;

import java.util.*;
public class RecursiveDec2Bin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        if (num == 0) {
            System.out.println("Binary: 0");
        } else {
            System.out.println("Binary: " + toBinary(num));
        }
    }
    public static String toBinary(int n) {
        if (n == 0) {
            return "";
        } else{
            return toBinary(n / 2) + (n % 2);
        }
    }
}

