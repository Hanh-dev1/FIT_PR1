package Tutorial_02;

import java.util.Scanner;
public class Interger_digits_sum {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a number between 0 and 1000: ");
        int number = sc.nextInt();

        int digit1 = number % 10; //lấy số cuối
        int digit2 = (number / 10) % 10; //lấy số th2 từ phải sang
        int digit3 = (number / 100) % 10; //lấy số th3
        int digit4 = (number / 1000) % 10; //lấy số th4

        int sum = digit1 + digit2 + digit3 + digit4;

        System.out.println("The sum of the digits is: " + sum);
    }
}
