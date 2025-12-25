package Tutorial_03.Calendar;

import java.util.Scanner;
public class Day_of_a_month {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);
        int days = 0;
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        System.out.print("Enter a month: ");
        String month = sc.next();

        switch (month) {
            case "Jan":
            case "Mar":
            case "May":
            case "Jul":
            case "Aug":
            case "Oct":
            case "Dec":
                days = 31;
                break;
            case "Apr":
            case "Jun":
            case "Sep":
            case "Nov":
                days = 30;
                break;
            case "Feb":
                if ((year%4 == 0 && year%100 != 0) || (year%400 == 0)) {
                    days = 29;
                }else {
                    days = 28;
                }
                break;
            default:
                System.out.print("Invalid input");
        }
        System.out.print(month + " " + year + " has " + days + " days");
    }
}
