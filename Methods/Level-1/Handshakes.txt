import java.util.Scanner;
public class Handshakes{
    static int calculateHandshakes(int n){
	  return (n*(n-1))/2;
	  }
public static void main(String[] args){
     Scanner sc= new Scanner(System.in);
     System.out.print("enter number of student: ");
     int student=sc.nextInt();
	 
     int result= calculateHandshakes(student);	
     System.out.println("maximum handshakes=" + result);
    }
}	
	  