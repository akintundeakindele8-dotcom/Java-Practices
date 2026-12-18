import java.util.Scanner;
public class TaxCalculator{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter your salary: ");
			double salary = input.nextDouble();		if(salary > 599_999){
			double tax = 0.25 * salary;
			System.out.printf("Your tax is %.2f", tax);
		}
		else if(salary > 300_000){
			double tax = 0.15 * salary;
			System.out.printf("Your tax is %.2f", tax);
		}
		else{
						System.out.print("You owe no tax");
		}

		
	}
}