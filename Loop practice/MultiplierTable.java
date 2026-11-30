import java.util.Scanner;
public class MultiplierTable {
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number to multiply: ");
			int number = input.nextInt();
			int multiple = 1;
		for(int row = 1; row <= 12; row++){
			for(int column = 1; column <= number; column++){
				multiple = row * column;
				System.out.printf("%d x %d = %d\t", row, column, multiple);
			}
		System.out.println();
		}
	
	}


}
