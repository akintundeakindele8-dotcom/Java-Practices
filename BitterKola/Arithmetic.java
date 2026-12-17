import java.util.Scanner;
public class Arithmetic{
	public static int toSum(int number1, int number2){
		return  number1 + number2;
	}	
	public static int toProduct(int number1, int number2){
		return  number1 * number2;
		
	}
	public static int todifference(int number1, int number2){
		
		if(number1 > number2){
			return number1 - number2;
		}
			return number2 -  number1;

	}
	public static void toPrint(int number1, int number2, int difference, int product, int sum){
		if(number1 > 0 || number2 < 0 || number1 < 0 && number2 > 0
){
			System.out.printf("The difference %d and %d is %d%n", number1, number2, difference);
		}
		if(number1 <=0 && number2 <=0){
			System.out.printf("The product %d and %d is %d%n", number1, number2, product);
		}
		if(number1 > 0 && number2 > 0){
			System.out.printf("The sum of %d and %d is %d%n", number1, number2, sum);
		}
	}
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a positive or a negative number: ");
			int number1 = input.nextInt();
		System.out.print("Enter a positive or a negative number: ");
			int number2 = input.nextInt();
			
		toPrint(number1, number2, todifference(number1, number2), toProduct(number1, number2), toSum(number1, number2));
	}
}