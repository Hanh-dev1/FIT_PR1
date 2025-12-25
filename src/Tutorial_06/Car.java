package Tutorial_06;

public class Car {
    double efficiency;
    double gas;
    public Car(double e) {
        this.efficiency = e;
        this.gas = 0;
    }

    public void addGas(double amount) {
        gas += amount;
    }

    public void drive(double distance) {
        double gasUsed = distance/efficiency;
        if(gasUsed <= gas) {
            gas -= gasUsed;
            System.out.println("Car drove for " + distance + " km and used for " + gasUsed + " liters of gas");
        } else {
            distance = gas * efficiency;
            System.out.println("Car drove for " + distance + " km and used for " + gas + " liters of gas");
            gas = 0;
        }
    }

    public double getGasInTank() {
        return gas;
    }
}
