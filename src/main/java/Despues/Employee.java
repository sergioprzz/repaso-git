package Despues;

public class Employee {
    protected final double baseSalary;


    public Employee(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    public double monthlySalary() {
        return baseSalary;
    }

    public static Employee create(EmployeeType type, double baseSalary) {
        return switch (type) {
            case DEV -> new Developer(baseSalary);
            case QA -> new QaEngineer();
            case MANAGER -> new Manager();
        };
    }
}
