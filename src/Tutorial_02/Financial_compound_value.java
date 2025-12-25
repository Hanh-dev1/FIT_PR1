package Tutorial_02;

import java.util.Scanner;
public class Financial_compound_value {
    public static void main (String [] args) {
        double rate = 0.00417;
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the money you want to save each month: ");
        double money = sc.nextInt();

        double month1 = money*(1 + rate);
        System.out.println("After the first month, the value in the account becomes: " + month1);

        double month2 = (money + month1) * (1 + rate);
        System.out.println("After the second month, the value in the account becomes: " + month2);

        double month3 = (money + month2) * (1 + rate);
        System.out.println("After the third month, the value in the account becomes: " + month3);

        double month4 = (money + month3) * (1 + rate);
        System.out.println("After the four month, the value in the account becomes: " + month4);

        double month5 = (money + month4) * (1 + rate);
        System.out.println("After the fifth month, the value in the account becomes: " + month5);

        double month6 = (money + month5) * (1 + rate);
        System.out.println("After the sixth month, the value in the account becomes: " + month6);
    }
}
