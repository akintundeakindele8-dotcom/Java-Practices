//collect input for index and fins the total sum of elements in the array
import java.util.Scanner;
import java.util.Arrays;
public class SumOfArray{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	int[]number = new int[5];
	int sum = 0;
		for(int index = 0; index < 5; index++){
			System.out.print("Enter any number: ");
			number[index] = input.nextInt();
			sum += number[index];

		}
		System.out.println(Arrays.toString(number));
		System.out.printf("Sum is [%d]", sum);
		

	}

}