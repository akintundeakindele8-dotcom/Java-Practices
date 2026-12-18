import java.util.Scanner;
public class ReverseNumber{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a two digit number: ");
		int number = input.nextInt();
		int lastNumber = 0;
		int numberDigit = number;
		while(numberDigit > 0){
			lastNumber = (numberDigit % 10) + (lastNumber*10);
			numberDigit = (numberDigit - lastNumber) / 10;
		}
		if(lastNumber > number){
			System.out.printf("%d is larger than %d", lastNumber, number);
		}
		else if(lastNumber < number){
			System.out.printf("%d is smaller than %d", lastNumber, number);
		}
		else{
			System.out.printf("%d is equal to %d", lastNumber, number);
		}
	}	
}