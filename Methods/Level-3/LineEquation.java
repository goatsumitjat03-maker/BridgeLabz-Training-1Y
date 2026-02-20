import java.util.Scanner;

public class LineEquation {

    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

        public static double[] calculateLineEquation(double x1, double y1, double x2, double y2) {
        double slope = (y2 - y1) / (x2 - x1);   // m = (y2 - y1)/(x2 - x1)
        double intercept = y1 - slope * x1;     // b = y1 - m*x1
        return new double[]{slope, intercept};
    }

       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();
        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();
        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();
        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        double distance = calculateDistance(x1, y1, x2, y2);
        double[] lineEq = calculateLineEquation(x1, y1, x2, y2);

        System.out.println("\nEuclidean Distance = " + String.format("%.2f", distance));
        System.out.println("Equation of Line: y = " + String.format("%.2f", lineEq[0]) + "x + " + String.format("%.2f", lineEq[1]));
    }
}
