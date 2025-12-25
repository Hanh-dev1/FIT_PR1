package Tutorial_09;

import java.util.*;

public class BinarySearchDemo {
    public static int binarySearch(int[] A, int k, int low, int high) {
        if (high < low) {
            return -1;
        }

        int mid = (low + high) / 2;

        if (A[mid] == k) {
            return mid;
        } else if (A[mid] > k) {
            return binarySearch(A, k, low, mid - 1);
        } else {
            return binarySearch(A, k, mid + 1, high);
        }
    }

    public static void main(String[] args) {
        int[] array = {11, 12, 22, 25, 64};
        int key = 22;

        System.out.println("Array: " + Arrays.toString(array));
        System.out.println("Searching for: " + key);

        int index = binarySearch(array, key, 0, array.length - 1);

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found in the array.");
        }
    }
}
