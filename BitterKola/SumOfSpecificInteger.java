import java.util.Scanner;
public class SumOfSpecificInteger{
	public static int toSeperate(int number){
		int firstDigit = number / 10000 ;
		int lastDigit = number % 10;
		int sum = firstDigit + lastDigit;
		return sum;
	}
	public static void toPrint(int number, int sum){
		System.out.printf("The sum of the first and digit of %d is %d%n", number, sum);
	}
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a five digit number: ");	
			int number = input.nextInt();
		while(number < 10000 || number > 100000){
			System.out.print("Enter a five digit number: ");				number = input.nextInt();
		}
		toPrint(number, toSeperate(number));

	}
}