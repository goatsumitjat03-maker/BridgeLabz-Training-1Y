import java.util.Scanner;
public class StudentVoteChecker{
    public static boolean canStudentVote(int age){
	   if(age<0){
	   return false;
	   }
	   return age>=18;
	   }
	   public static void main(String[] args){
	     Scanner sc= new Scanner(System.in);
		 int[] ages = new int[10];
		 
		 for(int i = 0;i < ages.length;i++){
		 System.out.print("enter age of student "+(i + 1) +" :");
		 ages[i]=sc.nextInt();
		 }
		 System.out.println("\nVoting eligibility results: ");
		 for(int i=0; i<ages.length;i++){
		   if(canStudentVote(ages[i])){
		     System.out.println("student" + (i+1) + " (age" + ages[i] + ") can vote: ");
		} else{
		   System.out.println("student" + (i+1) +"(age" + ages[i] +") cannot vote: ");
		   }
		 }
	}
}	
    		
	