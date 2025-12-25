package Tutorial_07;

public class EmployeeTester {
    public static void main(String[] args) {
        Employee em = new Employee("Harry Jones", 50000);
        System.out.println(em.getName() + " is paid $" + em.getSalary() + " per month.");
        em.raiseSalary(10);
        System.out.println("After a 10% raise:");
        System.out.println(em.getName() + " is paid $" + em.getSalary() + " per month.");
    }
}
