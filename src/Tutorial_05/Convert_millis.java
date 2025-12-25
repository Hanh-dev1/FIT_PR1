package Tutorial_05;

public class Convert_millis {
    public static void main (String [] args) {
        System.out.println(convertMillis(1000));
        System.out.println(convertMillis(3601000));
        System.out.println(convertMillis(-92233));
        System.out.println(convertMillis(555550000));
    }

    public static String convertMillis(long millis) {
        if (millis < 0) {
            return "Invalid parameter: millis should not be negative";
        } else {
            long totalSeconds = millis / 1000;
            long hours = totalSeconds / 3600;
            long minutes = (totalSeconds % 3600) / 60;
            long seconds = totalSeconds % 60;
            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        }
    }
}
