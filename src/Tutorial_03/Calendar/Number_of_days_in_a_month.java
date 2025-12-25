package Tutorial_03.Calendar;

import java.util.Scanner;
public class Number_of_days_in_a_month {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);
        int days = 0;
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        System.out.print("Enter number of month: ");
        int month = sc.nextInt();

        String monthName = "";

        switch (month) {
            case 1:
                monthName = "January";
            case 3:
                monthName = "March";
            case 5:
                monthName = "May";
            case 7:
                monthName = "July";
            case 8:
                monthName = "August";
            case 10:
                monthName = "October";
            case 12:
                monthName = "December";
                days = 31;
                break;
            case 4:
                monthName = "April";
            case 6:
                monthName = "June";
            case 9:
                monthName = "September";
            case 11:
                monthName = "November";
                days = 30;
                break;
            case 2:
                monthName = "February";
                if ((year%4 == 0 && year%100 != 0) || (year%400 == 0)) {
                    days = 29;
                } else {
                    days = 28;
                }
                break;
            default:
                System.out.print("Invalid input");
        }
        System.out.print(monthName + " " + year + " had " + days + " days ");
    }
}
