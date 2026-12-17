import java.util.Scanner;
public class ComparingIntegers{
	public static void main(){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");
			int number = input.nextInt();
		int square = number * number;
		if(number > 100 && square > 100){
			System.out.printf("%d and %d > 100%n", number, square);
		}
		if(number < 100  && square < 100){
			System.out.printf("%d and %d < 100%n", number, square);
		}
		if(number != 100 && square != 100){
			System.out.printf("%d and %d is not equals to 100%n", number, square);
		}
		if(number == 100 && square == 100){
			System.out.printf("%d and %d is equals to 100%n", number, square);
		}

	}
}