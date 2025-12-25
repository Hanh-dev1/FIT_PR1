package Tutorial_05;

import java.util.*;
public class Quadratic_equation {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a, b, c: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        System.out.println(solveQuadraticEquation(a,b,c));
    }

    public static String solveLinearEquation(double a, double b) {
        if( a == 0) {
            if( b == 0) {
                return "The equation has infinitely many solutions.";
            } else {
                return "The equation has no solution.";
            }
        } else {
            double x = -b / a;
            return "The solution to the linear equation is x = " + x;
        }
    }
    public static String solveQuadraticEquation(double a, double b, double c) {
        if( a == 0) {
            return solveLinearEquation(b,c);
        }

        double delta = Math.pow(b, 2) - (4*a*c);
        if( delta > 0) {
            double x1 = (-b + Math.sqrt(delta)) / (2*a);
            double x2 = (-b - Math.sqrt(delta)) / (2*a);
            return "The equation has two real roots: x1 = " + x1 + ", x2 = " + x2;
        } else if( delta == 0) {
            double x = -b / (2*a);
            return "The equation has one real root: x = " + x;
        } else {
            return "The equation has no real roots.";
        }
    }
}
