import java.util.Scanner;
public class SumNaturalNumber{
    static int findSum(int n){
	int sum = 0;
	for(int i =1;i<=n;i++){
	  sum+=i;
	}
     return sum;
}
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("enter n: ");
     int n= sc.nextInt();
    System.out.println("sum of first" + n + " natural number = " + findSum(n));
  }
}  