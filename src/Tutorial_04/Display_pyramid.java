package Tutorial_04;

import java.util.*;
public class Display_pyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of lines: ");
        int lines = sc.nextInt();

        if (lines < 1 || lines > 15) {
            System.out.println("Invalid number of lines: Should be an integer from 1 to 15.");
            return;
        }

        for (int i = 1; i <= lines; i++) {
            for (int space = 0; space < lines - i; space++) {
                System.out.printf("%4s", "");
            }

            for (int j = i; j >= 1; j--) {
                System.out.printf("%4d", j);
            }

            for (int j = 2; j <= i; j++) {
                System.out.printf("%4d", j);
            }
            System.out.println();
        }
    }
}
