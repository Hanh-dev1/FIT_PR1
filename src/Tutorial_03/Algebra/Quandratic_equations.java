package Tutorial_03.Algebra;

import java.util.Scanner;
public class Quandratic_equations {
    public static void main (String [] args) {
        double r1, r2;
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a, b, c: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double discriminant = Math.pow(b, 2) - (4*a*c);

        if (a == 0 ) {
            System.out.print("Invalid input");
        } else {
            if (discriminant == 0) {
                r1 = -b/(2*a);
                System.out.print("The equation has one root: " + r1);
            } else if (discriminant > 0) {
                r1 = (-b + Math.sqrt(discriminant))/(2*a);
                r2 = (-b - Math.sqrt(discriminant))/(2*a);
                System.out.print("The equation has two roots: " + r1 + " and " + r2);
            }else {
                System.out.print("The equation has no real roots ");
            }
        }
    }
}
