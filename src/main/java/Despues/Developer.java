package Despues;

public class Developer extends Employee {
    public Developer(double baseSalary) {
        super(baseSalary);
    }

    @Override
    public double monthlySalary() {
        return baseSalary + 200;
    }
}
