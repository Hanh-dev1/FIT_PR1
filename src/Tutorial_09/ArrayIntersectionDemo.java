package Tutorial_09;

import java.util.*;
public class ArrayIntersectionDemo {
    public static Set<Integer> intersect(int[] A, int[] B) {
        // Convert arrays to sets
        Set<Integer> setA = new HashSet<>();
        for (int a : A) {
            setA.add(a);
        }

        Set<Integer> setB = new HashSet<>();
        for (int b : B) {
            setB.add(b);
        }

        // Ensure setA is smaller for efficiency
        if (setA.size() > setB.size()) {
            Set<Integer> temp = setA;
            setA = setB;
            setB = temp;
        }

        Set<Integer> C = new HashSet<>();

        // Find intersection
        for (int x : setA) {
            if (setB.contains(x)) {
                C.add(x);
            }
        }
        return C;
    }

    public static void main(String[] args) {
        int[] arrayA = {1, 2, 3, 4, 5};
        int[] arrayB = {3, 4, 5, 6, 7};

        System.out.println("Array A: " + Arrays.toString(arrayA));
        System.out.println("Array B: " + Arrays.toString(arrayB));

        Set<Integer> intersection = intersect(arrayA, arrayB);

        System.out.println("Intersection: " + intersection);
    }
}
