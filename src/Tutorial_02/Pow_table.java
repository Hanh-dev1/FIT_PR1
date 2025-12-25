package Tutorial_02;

public class Pow_table {
    public static void main (String [] args) {
        System.out.println("a   b   pow(a, b) ");
        System.out.println("1   2   " + (int) Math.pow(1, 2));
        System.out.println("2   3   " + (int) Math.pow(2, 3));
        System.out.println("3   4   " + (int) Math.pow(3, 4));

        System.out.println("---------------");

        System.out.printf("%-6s %-6s %6s", "a", "b", "pow(a,b)");
        System.out.println();

        System.out.printf("%-6s %-3s %4s", "1", "2",(int) Math.pow(1, 2));
        System.out.println();

        System.out.printf("%-6s %-6s %6s", "2", "3",(int) Math.pow(2, 3));
        System.out.println();

        System.out.printf("%-6s %-6s %6s", "3", "4",(int) Math.pow(3, 4));
        System.out.println();
    }
}
