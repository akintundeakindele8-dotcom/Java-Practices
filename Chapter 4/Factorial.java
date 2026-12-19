import java.util.Scanner;
public class Factorial{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter number to find factorial: ");
			int number = input.nextInt();
			int product = 1;
		while(number > 0){
			product *= number;
			number--;
		}
		System.out.print(product);
	}	
}