import java.util.Scanner;
public class ArithmeticSmallestAndLargest{
	public static void main(){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");
			int number = input.nextInt();
		System.out.print("Enter a number: ");
			int number2 = input.nextInt();
		System.out.print("Enter a number: ");
			int number3 = input.nextInt();
		double sum = number + number2 + number3;
		double average = sum / 3;
		int product = number * number2 * number3;
		int largest = number;
		if(number2 > number && number > number3 ){
			System.out.printf("%d is the largest", number2);
		}
		else if(number3 > number && number > number2 ){
			System.out.printf("%d is the largest", number3);
		}
		else if(number2 > number3 && number3 > number){
			System.out.printf("%d is the largest", number2 );
		}
		else if(number3 > number2 && number2 > number){
			System.out.printf("%d is the largest", number3 );
		}
		else{
			System.out.printf("%d is the largest", number );
		}
	}	
}