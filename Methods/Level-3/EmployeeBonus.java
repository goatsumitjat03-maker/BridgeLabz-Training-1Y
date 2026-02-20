import java.util.Random;

public class EmployeeBonus {

    public static int[][] generateEmployeeData(int size) {
        Random rand = new Random();
        int[][] data = new int[size][2]; // [salary, yearsOfService]

        for (int i = 0; i < size; i++) {
            data[i][0] = rand.nextInt(90000) + 10000; // 5-digit salary (10000–99999)
            data[i][1] = rand.nextInt(11); // years of service (0–10)
        }
        return data;
    }

    public static double[][] calculateBonus(int[][] data) {
        double[][] result = new double[data.length][2]; // [newSalary, bonus]

        for (int i = 0; i < data.length; i++) {
            int salary = data[i][0];
            int years = data[i][1];
            double bonusRate = (years > 5) ? 0.05 : 0.02;
            double bonus = salary * bonusRate;
            double newSalary = salary + bonus;

            result[i][0] = newSalary;
            result[i][1] = bonus;
        }
        return result;
    }

    public static void calculateTotals(int[][] oldData, double[][] newData) {
        double totalOldSalary = 0, totalNewSalary = 0, totalBonus = 0;

        for (int i = 0; i < oldData.length; i++) {
            totalOldSalary += oldData[i][0];
            totalNewSalary += newData[i][0];
            totalBonus += newData[i][1];
        }

        System.out.println("\n--- Company Totals ---");
        System.out.println("Total Old Salary = " + totalOldSalary);
        System.out.println("Total New Salary = " + totalNewSalary);
        System.out.println("Total Bonus Paid = " + totalBonus);
    }

    public static void main(String[] args) {
        int[][] employees = generateEmployeeData(10);
        double[][] updated = calculateBonus(employees);

        System.out.println("Employee Data (Salary, Years, Bonus, New Salary):");
        System.out.println("--------");
        for (int i = 0; i < employees.length; i++) {
            System.out.printf("Emp %2d | Old Salary: %6d | Years: %2d | Bonus: %8.2f | New Salary: %8.2f\n",
                    (i + 1), employees[i][0], employees[i][1], updated[i][1], updated[i][0]);
        }

        calculateTotals(employees, updated);
    }
}
