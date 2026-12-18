import java.util.Scanner;
public class InputValidation{
	public static void main (String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter 1 or 2: ");
		int num = input.nextInt();
		
	
	while(num != 1 && num != 2){
		System.out.print("Enter valid number: ");
		num = input.nextInt();
	
		if(num == 1 && num == 2){
		System.out.print("Thank you for partcipating");
		}
	}	
	}
}	