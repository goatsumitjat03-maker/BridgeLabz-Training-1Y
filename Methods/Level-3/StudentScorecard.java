import java.util.Random;
import java.util.Scanner;

public class StudentScorecard {

       public static int[][] generateScores(int students) {
        Random rand = new Random();
        int[][] scores = new int[students][3]; // Physics, Chemistry, Math

        for (int i = 0; i < students; i++) {
            scores[i][0] = rand.nextInt(41) + 60; // Physics (60–100)
            scores[i][1] = rand.nextInt(41) + 60; // Chemistry (60–100)
            scores[i][2] = rand.nextInt(41) + 60; // Math (60–100)
        }
        return scores;
    }

      public static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3]; // total, average, percentage

        for (int i = 0; i < scores.length; i++) {
            int total = scores[i][0] + scores[i][1] + scores[i][2];
            double average = total / 3.0;
            double percentage = (total / 300.0) * 100;

            results[i][0] = total;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }
        return results;
    }

       public static String getGrade(double percentage) {
        if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else if (percentage >= 40) return "E";
        else return "R";
    }

       public static void displayScorecard(int[][] scores, double[][] results) {
        System.out.println("\n--- Student Scorecard ---");
        System.out.println("ID\tPhysics\tChemistry\tMath\tTotal\tAverage\tPercentage\tGrade");

        for (int i = 0; i < scores.length; i++) {
            System.out.println((i + 1) + "\t" +
                    scores[i][0] + "\t" +
                    scores[i][1] + "\t\t" +
                    scores[i][2] + "\t" +
                    (int)results[i][0] + "\t" +
                    results[i][1] + "\t" +
                    results[i][2] + "%\t\t" +
                    getGrade(results[i][2]));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        int[][] scores = generateScores(students);
        double[][] results = calculateResults(scores);

        displayScorecard(scores, results);
    }
}
