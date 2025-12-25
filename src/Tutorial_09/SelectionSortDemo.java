package Tutorial_09;

import java.util.*;

public class SelectionSortDemo {
    public static int[] selectionSort(int[] A) {
        int n = A.length;
        int[] B = new int[n];

        for (int i = 0; i < n; i++) {
            B[i] = A[i];
        }

        for (int i = 0; i < n; i++) {
            int p = i;
            for (int j = i + 1; j < n; j++) {
                if (B[j] < B[p]) {
                    p = j;
                }
            }
            // Swap B[i] and B[p]
            int temp = B[i];
            B[i] = B[p];
            B[p] = temp;
        }

        return B;
    }

    public static void main(String[] args) {
        int[] array = {64, 25, 12, 22, 11};

        System.out.println("Original array: " + Arrays.toString(array));

        int[] sortedArray = selectionSort(array);

        System.out.println("Sorted array: " + Arrays.toString(sortedArray));
    }
}
