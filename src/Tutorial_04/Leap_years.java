package Tutorial_04;

public class Leap_years {
    public static void main (String[] args) {
        int count = 0; //số phân tử trong 1 dòng
        int totalLeapyears = 0;
        System.out.println("All the leap years from 101 to 2100: ");
        for(int i = 101; i <= 2100; i++) {
            if ((i%4 == 0 && i%100 != 0) || (i%400 == 0)){
                System.out.print(i + " ");
                count++;
                totalLeapyears++;

                if (count%10 == 0) { //đủ 10 phần tử trong 1 dòng thì xuống dòng
                    System.out.println();
                }
            }
        }
        System.out.println();
        System.out.println("Total number of leap years in this period: " + totalLeapyears);
    }
}
