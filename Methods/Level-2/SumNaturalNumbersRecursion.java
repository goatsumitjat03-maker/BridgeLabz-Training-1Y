import java.util.Scanner;

public class SumNaturalNumbersRecursion {
    public static int sumRecursive(int n) {
        if (n == 1) return 1;
        return n + sumRecursive(n - 1);
    }

    public static int sumFormula(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a natural number (n > 0).");
            return;
        }

        int recursiveSum = sumRecursive(n);
        int formulaSum = sumFormula(n);

        System.out.println("Recursive sum = " + recursiveSum);
        System.out.println("Formula sum = " + formulaSum);

        if (recursiveSum == formulaSum)
            System.out.println("Both results match!");
        else
            System.out.println("error found!");
    }
}
