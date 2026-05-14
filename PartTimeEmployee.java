package Exercise1;

public class PartTimeEmployee extends Employee implements Taxable {
    double hourlyRate;
    int hoursWorked;
    String employeeName;


    PartTimeEmployee(int id,  String name,double hourlyRate, int hoursWorked) {
        this.employeeId = id;
        this.name = name;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculateSalary() {
        salary = (hourlyRate * hoursWorked) - calculateTax();
        return salary;
    }

    @Override
    public double calculateTax() {
        return (hourlyRate * hoursWorked) * 0.05; // 5% canshuur
    }
}
