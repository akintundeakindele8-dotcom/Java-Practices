import java.util.Scanner;
public class FizzBuzz2{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");
			int number = input.nextInt();
		if(number % 3 == 0 && number % 5 == 0){
			System.out.print("FizzBuzz");
		}
		else if(number % 5 == 0){
			System.out.print("Fizz");
		}
		else if(number % 3 == 0){
			System.out.print("Buzz");
		}
		else{
			System.out.print(number);
		}

	}
	
}