package Exercise1;

public class FullTimeEmployee extends Employee implements Taxable, BonusEligible {

    double baseSalary;
    FullTimeEmployee(int id,  String name,double baseSalary) {
        this.employeeId = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    @Override
    double calculateSalary() {
        salary = baseSalary + calculateBonus() - calculateTax();
        return salary;
    }

    @Override
    public double calculateTax() {
        return baseSalary * 0.1; // 10% canshuur
    }

    @Override
    public double calculateBonus() {
        return baseSalary * 0.05; // 5% gunno
    }
}
