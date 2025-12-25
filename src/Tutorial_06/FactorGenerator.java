package Tutorial_06;

public class FactorGenerator {
    int number;
    int factor = 2;

    public FactorGenerator(int n) {
        this.number = n;
    }

    public int nextFactor() {
        while (number % factor != 0) {
            factor++;
        }
        number /= factor;
        return factor;
    }

    public void hasMoreFactor() {
        while (number > 1) {
            int result = nextFactor();
            System.out.print(result + " ");
        }
    }
}
