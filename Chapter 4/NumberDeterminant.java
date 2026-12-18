import java.util.Scanner;
public class NumberDeterminant{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
			System.out.print("Enter any number: ");
		int num = input.nextInt();
		if (num == 0){
			System.out.print("The number is zero.");
		}	
		if (num <= -1){
			System.out.print("The number is negative.");
		}	
		if(num >= 1){
			System.out.print("The Number is positive.");
		}
	}		
}	