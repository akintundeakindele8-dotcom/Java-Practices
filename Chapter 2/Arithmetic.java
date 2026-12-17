import java.util.Scanner;
public class Arithmetic{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int sum = 0;
		System.out.print("Enter a number: ");
			int number1 = input.nextInt();
		System.out.print("Enter another number: ");
			int number2 = input.nextInt();
		sum = number1 + number2;
		System.out.printf("The sum of %d and %d is %d", number1, number2, sum);
		
	}
}