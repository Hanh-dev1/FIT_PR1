package Tutorial_03.Geometry;

import java.util.Scanner;
public class Point_in_a_triangle {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a point's x- and y-coordinates: ");
        double x = sc.nextDouble();
        double y = sc.nextDouble();

        if (Math.abs(x) <= 200 && Math.abs(y) <= 100) {
            System.out.print("The point is in the triangle ");
        } else {
            System.out.print("The point is not in the triangle ");
        }
    }
}
