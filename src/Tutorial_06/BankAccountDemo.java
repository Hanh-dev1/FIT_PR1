package Tutorial_06;

public class BankAccountDemo {
    public static void main (String [] args) {
        BankAccount acc1 = new BankAccount("Gojo",1000,4);
        System.out.println(acc1);
        BankAccount acc2 = new BankAccount("Gojo",200,5);
        acc1.transfer(acc2, 350);
        System.out.println("After transfered: ");
        System.out.println(acc1);
        System.out.println(acc2);
    }
}
