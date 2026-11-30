import java.util.Scanner;
import java.util.Arrays;
public class LargestArray{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	int maxValue = 0;
	int[]number = new int[5];
		for(int index = 0; index < 5; index++){
			System.out.println("Enter any number: ");
			number[index] = input.nextInt();
			
				if(number[index] > maxValue){
					maxValue = number[index];
					
			 	}
			
		}
System.out.printf("The largest is [%d]", maxValue);

	}
}
