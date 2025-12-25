package Tutorial_07;

import java.util.*;
public class ThousandSeparatingComma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Please enter an integer between 1000 and 999999: ");
            int number = sc.nextInt();

            if (number < 1000 || number > 999999) {
                System.out.println("Error: Number must be between 1000 and 999999.");
            } else {
                String formatted = String.format("%,d", number);
                System.out.println(formatted);
            }

        } catch (Exception e) {
            System.out.println("Error: Please enter a valid integer.");
        } finally {
            sc.close();
        }
    }
}
