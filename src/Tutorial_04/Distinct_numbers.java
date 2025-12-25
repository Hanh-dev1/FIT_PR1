package Tutorial_04;

import java.util.*;
public class Distinct_numbers {
    public static void main (String [] args) {
        int[] distinct = new int[10];
        int count = 0;

        Scanner sc = new Scanner (System.in);
        System.out.print("Enter ten numbers: ");
        System.out.println();
        for(int i = 0; i < 10; i++) {
            int number = sc.nextInt();

            boolean isDistinct = true;
            for(int j = 0; j < count; j++) {
                if (distinct[j] == number) {
                    isDistinct = false;
                    break;
                }
            }
            if(isDistinct) {
                distinct[count] = number;
                count++;
            }
        }
        System.out.println("The number of distinct numbers is " + count);
        System.out.print("The distinct numbers are:");
        for (int i = 0; i < count; i++) {
            System.out.print(" " + distinct[i]);
        }
    }
}
