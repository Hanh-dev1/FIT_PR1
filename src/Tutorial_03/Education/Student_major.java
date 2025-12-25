package Tutorial_03.Education;

import java.util.Scanner;
public class Student_major {
    public static void main (String [] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter two characters: ");
        String characters = sc.next();

        char majorCode = characters.charAt(0);
        char yearCode = characters.charAt(1);

        String major = "";
        String year = "";

        //char ->>> 'M'
        //String ->>> "M"
        switch (majorCode) {
            case 'M':
                major = "Mathematics";
                break;
            case 'C':
                major = "Computer Science";
                break;
            case 'I':
                major = "Information Technology";
                break;
            default:
                System.out.print("Invalid input");
                return;
        }

        switch (yearCode) {
            case '1':
                year = "Freshman";
                break;
            case '2':
                year = "Sophomore";
                break;
            case '3':
                year = "Junior";
                break;
            case '4':
                year = "Senior";
                break;
            default:
                System.out.print("Invalid input");
                return;
        }
        System.out.print(major + " " + year);
    }
}
