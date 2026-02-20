import java.util.Scanner;
public class AtheleteRun{
    static int calculateRounds(double a,double b,double c){
        double perimeter = a+b+c;
        return(int)Math.ceil(5000/perimeter);

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter side 1:");
        double s1 = sc.nextDouble();
        System.out.println("Enter side 2:");
        double s2 = sc.nextDouble();
        System.out.println("Enter side 3:");
        double s3 = sc.nextDouble();
        int rounds = calculateRounds(s1,s2,s3);
        System.out.println("The athlete needs to run " + rounds + " rounds to complete 5 kilometers.");
        
}
}