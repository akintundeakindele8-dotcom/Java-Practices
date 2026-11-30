import java.util.Scanner;
public class MultiplicationTable{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	System.out.print("Enter a value to multiply: ");
	int number = input.nextInt();
	int square = 1;
	for(int row = 1; row <= 12; row++){
		for(int column = 1; column <= number; column++){
		square = row * column;
		System.out.printf("%d * %d = %d\t", row, column, square);
		}
System.out.println();
	}
	

	}
}