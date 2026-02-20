class EmployeeDetails {
    String name;
    int id;
    double salary;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();

        e1.name = "Sumit";
        e1.id = 101;
        e1.salary = 30000;

        e1.display();
    }
}