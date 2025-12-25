package Tutorial_02;

import java.util.Scanner;
public class Runway_length {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter speed and acceleration: ");
        double v = sc.nextDouble();
        double a = sc.nextDouble();

        double minLength = (Math.pow(v, 2))/(2*a);
        System.out.println("The minimum runway length for this airplane is: " + minLength);
    }
}
