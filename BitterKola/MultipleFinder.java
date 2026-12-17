import java.util.Scanner;
public class MultipleFinder{
	public static boolean findMultiple(int number1, int number2){
		if(number1 % number2 == 0){
			return true;
		}
		return false;
	}	
	public static void toPrint(int number1, int number2, boolean result){
	System.out.printf("Is %d a multiple of %d: %b", number1, number2, result);
	}	
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	System.out.print("Enter a number: ");
		int number1 = input.nextInt();
	System.out.print("Enter a number: ");
		int number2 = input.nextInt();
		
	toPrint(number1, number2,  findMultiple(number1, number2));
	}
}