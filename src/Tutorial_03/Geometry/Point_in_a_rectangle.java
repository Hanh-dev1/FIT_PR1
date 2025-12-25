package Tutorial_03.Geometry;

import java.util.Scanner;
public class Point_in_a_rectangle {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a point with two coordinates: ");
        double x = sc.nextDouble();
        double y = sc.nextDouble();

        if (Math.abs(x) <= 10/2 && Math.abs(y) <= 5/2) {
            System.out.print("Point ( " + x + ", " + y + ") is in the rectangle");
        } else {
            System.out.print("Point ( " + x + ", " + y + ") is not in the rectangle");
        }
    }
}
