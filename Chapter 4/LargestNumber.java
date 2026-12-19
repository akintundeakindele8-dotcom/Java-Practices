import java.util.Scanner;
public class LargestNumber{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
			System.out.print("Enter number of units: ");
			int number = input.nextInt();
		int counter = 1;
		int largest = number;
		int largest2 = number;
		while(counter <= 5){
			System.out.print("Enter number of units: ");
			number = input.nextInt();
			
			if(number > largest){
				largest = number;
			}
			if(largest2 > number){
				largest2 = number;
			}
			
			counter++;	
		
		}
		System.out.printf("The largest number is %d%n", largest);
		System.out.printf("The Second largest number is %d", largest2);
	}
}