import java.util.Scanner;
import java.util.Arrays;
public class InputNumber{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	int[]number = new int[5];
	for(int index = 0; index < 5; index++){
		System.out.print("Enter a number: ");
		number[index] = input.nextInt();


	}
		System.out.print(Arrays.toString(number));

	}
}