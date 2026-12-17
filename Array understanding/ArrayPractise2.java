import java.util.Arrays;
import java.util.Scanner;
public class ArrayPractise2{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		String[] genre;
		int storage;
		System.out.print("Enter size of the array: ");
			storage = input.nextInt();
		genre = new String[storage];
		for(int index = 0; index < genre.length; index++){
			System.out.print("Enter a genre: ");
				genre[index] = input.next();
		}
		
				for(String genres : genre){
			System.out.println(Arrays.toString[genres]);
			
		}
	}
	
	
	
}
