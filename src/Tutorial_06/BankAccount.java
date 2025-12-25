package Tutorial_06;

public class BankAccount {
    String holderName;
    double balance;
    double interestRate;
    int transaction;

    public BankAccount(String holderName, double initial, double interestRate) {
        this.holderName = holderName;
        this.balance = initial;
        this.transaction = 1;
        this.interestRate = interestRate;
    }

    public void deposit(double amount) {
        balance += amount;
        transaction++;
    }

    public void withdraw (double amount) {
        balance -= amount;
        transaction++;
    }

    public void annualInterest () {
        if(interestRate > 0) {
            double interest = balance * (interestRate/100);
            balance += interest;
            transaction++;
        }
    }

    public void transfer(BankAccount other, double amount) {
        double money = amount + 0.5;
        if (amount < 0) {
            System.out.println("Transfer amount must be positive");
            return;
        }
        if(balance >= money) {
            this.withdraw(money);
            other.deposit(amount);
            System.out.println(holderName + " has transfered $" + money + " to " + other);
        }
    }

    public String toString() {
        if(balance < 0) {
            return holderName + ", -$" + String.format("%.2f", Math.abs(balance));
        } else {
            return holderName + ", $" + String.format("%.2f",Math.abs(balance));
        }
    }
}
