import java.util.Scanner;
public class AnnualInterest{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);	
		System.out.print("Enter Bank balance: ");
			double balance = input.nextDouble();
		System.out.print("Enter annual interest rate: ");
			double rate = input.nextDouble();
		
		for(int time = 1; time <= 3; time++){
			double interest = balance * rate * time;
			System.out.printf("Your interest after %d number of years is %.2f%n", time, interest);		
		}
	}	
}