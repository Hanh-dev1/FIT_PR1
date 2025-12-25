package Tutorial_04;

import java.util.*;
public class Triangle_pattern {
    public static void printPatternA(int rows) {
        System.out.println("Pattern A");
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void printPatternB(int rows) {
        System.out.println("Pattern B");
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void printPatternC(int rows) {
        System.out.println("Pattern C");
        for (int i = 1; i <= rows; i++) {
            for (int s = 1; s <= rows - i; s++) {
                System.out.print("  ");
            }

            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void printPatternD(int rows) {
        System.out.println("Pattern D");
        for (int i = rows; i >= 1; i--) {
            for (int s = 1; s <= rows - i; s++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number of rows: ");
        int rows = input.nextInt();

        if (rows < 1 || rows > 9) {
            System.out.println("Invalid number of rows: Should be an integer from 1 to 9.");
        } else {
            printPatternA(rows);
            printPatternB(rows);
            printPatternC(rows);
            printPatternD(rows);
        }
    }
}
