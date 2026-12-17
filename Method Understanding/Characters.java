import java.util.Scanner;
public class Characters{
	public static void asterisks(int rowCounter, String fill){
		for(int row = 1; row <= rowCounter; row++){
			for(int star = 1; star < rowCounter; star++){
				System.out.print(fill);
			}
		System.out.println();
		}
	}
	
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter any word: ");
		String fill = input.nextLine();
		System.out.print("Enter number of rows: ");
		int numberOfRow = input.nextInt();

		asterisks(numberOfRow, fill);
	
	}	
	
}