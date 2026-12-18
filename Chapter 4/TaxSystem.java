import java.util.Scanner;
public class TaxSystem{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	int citizen = 1;
	int counter = 0;
	double total = 0;
	double tax = 0;
	
	
	
	
		while(citizen <= 3){
		System.out.print("Enter citizen earnings: ");
		int earning = input.nextInt();
		 
			if(earning < 30000){
			 tax = 0.15 * earning;
			System.out.printf("Tax is given as %.2f%n", tax);
			}
			else{
			 tax = 0.20 * earning;
			System.out.printf("Tax is given as %.2f%n", tax);
			}
		total += tax;
		citizen++;
		counter++;
		
		}
		if(counter == 3){
			System.out.printf("The total tax is %.2f", total);
		}
			
	}
}