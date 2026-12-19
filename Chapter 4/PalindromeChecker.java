import java.util.Scanner;
public class PalindromeChecker{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a 5 digit number: ");
			int number = input.nextInt();
			int reversedNumber = 0;

		while(number < 9999 || number > 100000){
			System.out.print("Enter a 5 digit number:  ");
				number = input.nextInt();
		}
		while(number > 0){
			int lastDigit = number % 10;
			reversedNumber = (reversedNumber * 10) + lastDigit;
			System.out.println(reversedNumber);
			number = number / 10;
			
		}
		if(reversedNumber == number){
			System.out.print("The number is a palindrome");
		}
		else{
			System.out.print("The number is a palindrome");
		}
	}
}