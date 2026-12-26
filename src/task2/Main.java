package task2;

interface Taxable {
    double calculateTax();
}

abstract class Employee {
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public abstract double calculateSalary();
}

class FullTimeEmployee extends Employee implements Taxable {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    @Override
    public double calculateTax() {
        return calculateSalary() * 0.10;
    }
}

class PartTimeEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, double hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[2];
        employees[0] = new FullTimeEmployee("Bilal", 101, 80000);
        employees[1] = new PartTimeEmployee("Maria", 102, 80, 300);

        for (Employee employee : employees) {
            String line = employee.getName() + " (ID " + employee.getId() + ") - Salary: "
                    + employee.calculateSalary();
            if (employee instanceof Taxable) {
                line += ", Tax: " + ((Taxable) employee).calculateTax();
            }
            System.out.println(line);
        }
    }
}
