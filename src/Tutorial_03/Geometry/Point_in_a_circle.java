package Tutorial_03.Geometry;

import java.util.Scanner;
public class Point_in_a_circle {
    public static void main (String [] args) {
        Scanner sc  = new Scanner (System.in);
        System.out.print("Enter a point with two coordinates: ");
        double x = sc.nextDouble();
        double y = sc.nextDouble();

        double distance = Math.sqrt(Math.pow(x,2) + Math.pow(y,2));

        if (distance <= 10) {
            System.out.print("Point ( " + x + ", " + y + ") is in the circle");
        } else {
            System.out.print("Point ( " + x + ", " + y + ") is not in the circle");
        }
    }
}
