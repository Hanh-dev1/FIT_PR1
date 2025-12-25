package Tutorial_05;

public class Linear_equation {
    public static void main (String [] args) {
        System.out.println(solveLinearEquation(5, -10));
        System.out.println(solveLinearEquation(0, 0));
        System.out.println(solveLinearEquation(0, 7));
        System.out.println(solveLinearEquation(-3, 9));
    }

    public static String solveLinearEquation (double a, double b) {
        if(a == 0) {
            if (b == 0) {
                return "The equation has infinitely many solutions.";
            } else {
                return "The equation has no solution.";
            }
        } else {
            double x = -b/a;
            return "The solution is x =  " + x;
        }
    }
}
