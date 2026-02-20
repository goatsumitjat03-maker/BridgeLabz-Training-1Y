abstract class Employee {
    private int employeeId;
    private String name;
    private double baseSalary;

    public Employee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public int getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }

    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("ID: " + employeeId + ", Name: " + name + ", Salary: " + calculateSalary());
    }
}

class FullTimeEmployee extends Employee {
    public FullTimeEmployee(int id, String name, double baseSalary) {
        super(id, name, baseSalary);
    }
    public double calculateSalary() {
        return getBaseSalary();
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorked) {
        super(id, name, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

interface Department {
    void assignDepartment(String dept);
    String getDepartmentDetails();
}

class DepartmentImpl implements Department {
    private String department;
    public void assignDepartment(String dept) { this.department = dept; }
    public String getDepartmentDetails() { return department; }
}

public class MainEMS {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee(1, "Amit", 50000);
        Employee e2 = new PartTimeEmployee(2, "Sumit", 500, 40);
        e1.displayDetails();
        e2.displayDetails();
    }
}