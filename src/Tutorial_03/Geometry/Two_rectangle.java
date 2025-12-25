package Tutorial_03.Geometry;

import java.util.Scanner;
public class Two_rectangle {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter r1's center x-, y-coordinates, width, and height: ");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double w1 = sc.nextDouble();
        double h1 = sc.nextDouble();

        System.out.print("Enter r2's center x-, y-coordinates, width, and height: ");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double w2 = sc.nextDouble();
        double h2 = sc.nextDouble();

        if ((Math.abs(x2 - x1) <= (w1-w2) / 2) && (Math.abs(y2 - y1) <= (h1-h2) / 2)) {
            System.out.print("r2 is inside r1");
        } else if ((Math.abs(x2 - x1) <= (w1+w2) / 2) && (Math.abs(y2 - y1) <= (h1+h2) / 2)) {
            System.out.print("r2 overlaps r1");
        } else {
            System.out.print("r2 does not overlap r1");
        }
    }
}
