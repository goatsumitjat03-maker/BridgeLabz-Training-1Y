import java.util.Scanner;

public class BMICalculator {
   
    public static double calculateBMI(double weight, double heightCm) {
        double heightMeters = heightCm / 100.0; // convert cm to meters
        return weight / (heightMeters * heightMeters);
    }
  
    public static String getBMIStatus(double bmi) {
        if (bmi <= 18.4) return "Underweight";
        else if (bmi <= 24.9) return "Normal";
        else if (bmi <= 39.9) return "Overweight";
        else return "Obese";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        double[][] teamData = new double[10][3];
        String[] bmiStatus = new String[10];
      
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter weight (kg) of member " + (i + 1) + ": ");
            teamData[i][0] = sc.nextDouble();

            System.out.print("Enter height (cm) of member " + (i + 1) + ": ");
            teamData[i][1] = sc.nextDouble();
        
            teamData[i][2] = calculateBMI(teamData[i][0], teamData[i][1]);
          
            bmiStatus[i] = getBMIStatus(teamData[i][2]);
       }
        System.out.println("\n--- BMI Report for Team ---");
        for (int i = 0; i < 10; i++) {
            System.out.println("Member " + (i + 1) + " | Weight: " + teamData[i][0] + " kg" +
                               " | Height: " + teamData[i][1] + " cm" + " | BMI: " + String.format("%.2f", teamData[i][2]) + " | Status: " + bmiStatus[i]);
        }
    }
}
