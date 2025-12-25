package Tutorial_04;

import java.util.*;
public class Sort_students {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Number of students: ");
        int n = Integer.parseInt(sc.nextLine());

        if (n <= 0) {
            System.out.println("Error: No students to sort.");
            return;
        }

        String[] name = new String[n];
        int[] score = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + ": ");
            name[i] = sc.nextLine();

            System.out.println("Student " + (i + 1) + "'score: ");
            score[i] = Integer.parseInt(sc.nextLine());
        }

        for(int i = 0; i < n; i++) {
            if (score[i] < 0 || score[i] > 100) {
                System.out.println("Invalid score: The score cannot be negative or exceed 100.");
                return;
            }
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (score[j] > score[i]) {
                    int tempScore = score[i];
                    score[i] = score[j];
                    score[j] = tempScore;

                    String tempName = name[i];
                    name[i] = name[j];
                    name[j] = tempName;
                }
            }
        }
        System.out.print("List of students: ");
        for (int i = 0; i < n; i++) {
            System.out.print(name[i] + "(" + score[i] + ")");
            if (i < n-1) {
                System.out.print(", ");
            } else {
                System.out.print(".");
            }
        }
        System.out.println();
    }
}
