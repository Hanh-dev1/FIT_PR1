package Tutorial_02;

import java.util.Scanner;
public class Counting_monetary_units {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the amount as a decimal number: ");
        double decimalNumber = sc.nextDouble();

        int Cents = (int)(decimalNumber * 100);

        int dollars = Cents / 100;
        int remainingCents = Cents % 100;

        int quarters = remainingCents / 25;
        remainingCents = Cents % 25;

        int dimes = remainingCents / 10;
        remainingCents = remainingCents % 10;

        int nickels = remainingCents / 5;
        int pennies = remainingCents % 5;

        System.out.print("Cents = " + Cents);
        System.out.println();

        System.out.print("Dollars = " + dollars);
        System.out.println();

        System.out.print("Quarters = " + quarters);
        System.out.println();

        System.out.print("Dimes = " + dimes);
        System.out.println();

        System.out.print("Nickels = " + nickels);
        System.out.println();
    }
}
